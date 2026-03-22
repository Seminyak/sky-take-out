package com.ruoyi.common.utils.file;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.qiniu.common.QiniuException;
import com.qiniu.http.Response;
import com.qiniu.storage.Configuration;
import com.qiniu.storage.Region;
import com.qiniu.storage.UploadManager;
import com.qiniu.util.Auth;
import com.ruoyi.common.config.QiniuConfig;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;

/**
 * 七牛云上传工具类
 * 
 * @author ruoyi
 */
@Component
public class QiniuUtils
{
    @Autowired
    private QiniuConfig qiniuConfig;

    /**
     * 上传文件到七牛云
     * 
     * @param file 上传的文件
     * @return 文件访问URL
     */
    public String upload(MultipartFile file) throws IOException
    {
        // 1. 获取文件名
        String originalFilename = file.getOriginalFilename();
        if (StringUtils.isEmpty(originalFilename))
        {
            throw new ServiceException("文件名不能为空");
        }

        // 2. 生成唯一文件名
        String fileName = generateFileName(originalFilename);

        // 3. 获取文件流
        InputStream inputStream = file.getInputStream();

        try
        {
            // 4. 构造一个带指定Region对象的配置类（自动选择区域）
            Configuration cfg = new Configuration(Region.autoRegion());
            
            // 5. 创建上传管理器
            UploadManager uploadManager = new UploadManager(cfg);

            // 6. 生成上传凭证
            Auth auth = Auth.create(qiniuConfig.getAccessKey(), qiniuConfig.getSecretKey());
            String upToken = auth.uploadToken(qiniuConfig.getBucket());

            // 7. 上传文件
            Response response = uploadManager.put(inputStream, fileName, upToken, null, null);

            // 8. 检查上传是否成功
            if (!response.isOK())
            {
                throw new ServiceException("文件上传失败: " + response.bodyString());
            }

            // 9. 返回文件访问URL
            return getFileUrl(fileName);
        }
        catch (QiniuException e)
        {
            throw new ServiceException("七牛云上传异常: " + e.getMessage());
        }
        finally
        {
            if (inputStream != null)
            {
                inputStream.close();
            }
        }
    }

    /**
     * 上传字节数组到七牛云
     * 
     * @param bytes 文件字节数组
     * @param fileName 文件名
     * @return 文件访问URL
     */
    public String upload(byte[] bytes, String fileName) throws IOException
    {
        // 1. 生成唯一文件名
        String uniqueFileName = generateFileName(fileName);

        try
        {
            // 2. 构造一个带指定Region对象的配置类（自动选择区域）
            Configuration cfg = new Configuration(Region.autoRegion());
            
            // 3. 创建上传管理器
            UploadManager uploadManager = new UploadManager(cfg);

            // 4. 生成上传凭证
            Auth auth = Auth.create(qiniuConfig.getAccessKey(), qiniuConfig.getSecretKey());
            String upToken = auth.uploadToken(qiniuConfig.getBucket());

            // 5. 上传文件
            Response response = uploadManager.put(bytes, uniqueFileName, upToken);

            // 6. 检查上传是否成功
            if (!response.isOK())
            {
                throw new ServiceException("文件上传失败: " + response.bodyString());
            }

            // 7. 返回文件访问URL
            return getFileUrl(uniqueFileName);
        }
        catch (QiniuException e)
        {
            throw new ServiceException("七牛云上传异常: " + e.getMessage());
        }
    }

    /**
     * 生成唯一文件名
     * 格式：prefix/yyyy/MM/dd/uuid.ext
     * 
     * @param originalFilename 原始文件名
     * @return 唯一文件名
     */
    private String generateFileName(String originalFilename)
    {
        // 1. 获取文件扩展名
        String extension = "";
        int lastDotIndex = originalFilename.lastIndexOf(".");
        if (lastDotIndex > 0)
        {
            extension = originalFilename.substring(lastDotIndex);
        }

        // 2. 生成UUID
        String uuid = UUID.randomUUID().toString().replace("-", "");

        // 3. 获取日期路径 (yyyy/MM/dd)
        String datePath = DateUtils.datePath();

        // 4. 组合文件名：prefix/yyyy/MM/dd/uuid.ext
        return qiniuConfig.getPrefix() + datePath + "/" + uuid + extension;
    }

    /**
     * 获取文件访问URL
     * 
     * @param fileName 文件名
     * @return 文件访问URL
     */
    private String getFileUrl(String fileName)
    {
        String domain = qiniuConfig.getDomain();
        
        // 确保域名以http://或https://开头
        if (!domain.startsWith("http://") && !domain.startsWith("https://"))
        {
            domain = "http://" + domain;
        }
        
        // 确保域名不以/结尾
        if (domain.endsWith("/"))
        {
            domain = domain.substring(0, domain.length() - 1);
        }
        
        return domain + "/" + fileName;
    }

    /**
     * 验证文件类型
     * 
     * @param file 上传的文件
     * @param allowedExtension 允许的文件扩展名
     * @throws ServiceException 文件类型不允许
     */
    public void validateFile(MultipartFile file, String[] allowedExtension)
    {
        // 1. 检查文件大小
        long size = file.getSize();
        long maxSize = FileUploadUtils.DEFAULT_MAX_SIZE;
        if (size > maxSize)
        {
            throw new ServiceException("文件大小超出限制，最大允许 " + (maxSize / 1024 / 1024) + "MB");
        }

        // 2. 检查文件类型
        String fileName = file.getOriginalFilename();
        if (StringUtils.isEmpty(fileName))
        {
            throw new ServiceException("文件名不能为空");
        }

        String extension = FileUploadUtils.getExtension(file);
        if (allowedExtension != null && !FileUploadUtils.isAllowedExtension(extension, allowedExtension))
        {
            throw new ServiceException("不支持的文件类型: " + extension);
        }
    }
}

