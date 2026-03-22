package com.ruoyi.web.controller.common;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.file.MimeTypeUtils;
import com.ruoyi.common.utils.file.QiniuUtils;

/**
 * 文件上传控制器（七牛云）
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/file")
public class FileUploadController
{
    private static final Logger log = LoggerFactory.getLogger(FileUploadController.class);

    @Autowired
    private QiniuUtils qiniuUtils;

    private static final String FILE_DELIMETER = ",";

    /**
     * 上传图片（单个）
     */
    @PostMapping("/uploadImage")
    public AjaxResult uploadImage(MultipartFile file)
    {
        try
        {
            // 验证文件（仅允许图片）
            qiniuUtils.validateFile(file, MimeTypeUtils.IMAGE_EXTENSION);
            
            // 上传到七牛云
            String url = qiniuUtils.upload(file);
            
            AjaxResult ajax = AjaxResult.success("图片上传成功");
            ajax.put("url", url);
            ajax.put("fileName", url);
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            log.error("图片上传失败", e);
            return AjaxResult.error("图片上传失败: " + e.getMessage());
        }
    }

    /**
     * 上传图片（多个）
     */
    @PostMapping("/uploadImages")
    public AjaxResult uploadImages(List<MultipartFile> files)
    {
        try
        {
            List<String> urls = new ArrayList<String>();
            
            for (MultipartFile file : files)
            {
                // 验证文件（仅允许图片）
                qiniuUtils.validateFile(file, MimeTypeUtils.IMAGE_EXTENSION);
                
                // 上传到七牛云
                String url = qiniuUtils.upload(file);
                urls.add(url);
            }
            
            AjaxResult ajax = AjaxResult.success("图片上传成功");
            ajax.put("urls", StringUtils.join(urls, FILE_DELIMETER));
            ajax.put("urlList", urls);
            return ajax;
        }
        catch (Exception e)
        {
            log.error("图片批量上传失败", e);
            return AjaxResult.error("图片批量上传失败: " + e.getMessage());
        }
    }

    /**
     * 上传视频（单个）
     */
    @PostMapping("/uploadVideo")
    public AjaxResult uploadVideo(MultipartFile file)
    {
        try
        {
            // 验证文件（仅允许视频）
            qiniuUtils.validateFile(file, MimeTypeUtils.VIDEO_EXTENSION);
            
            // 上传到七牛云
            String url = qiniuUtils.upload(file);
            
            AjaxResult ajax = AjaxResult.success("视频上传成功");
            ajax.put("url", url);
            ajax.put("fileName", url);
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            log.error("视频上传失败", e);
            return AjaxResult.error("视频上传失败: " + e.getMessage());
        }
    }

    /**
     * 上传媒体文件（图片或视频）
     */
    @PostMapping("/uploadMedia")
    public AjaxResult uploadMedia(MultipartFile file)
    {
        try
        {
            // 验证文件（允许图片和视频）
            qiniuUtils.validateFile(file, MimeTypeUtils.MEDIA_EXTENSION);
            
            // 上传到七牛云
            String url = qiniuUtils.upload(file);
            
            AjaxResult ajax = AjaxResult.success("文件上传成功");
            ajax.put("url", url);
            ajax.put("fileName", url);
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            log.error("媒体文件上传失败", e);
            return AjaxResult.error("媒体文件上传失败: " + e.getMessage());
        }
    }

    /**
     * 上传文件（通用）
     */
    @PostMapping("/uploadFile")
    public AjaxResult uploadFile(MultipartFile file)
    {
        try
        {
            // 验证文件（允许所有默认类型）
            qiniuUtils.validateFile(file, MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION);
            
            // 上传到七牛云
            String url = qiniuUtils.upload(file);
            
            AjaxResult ajax = AjaxResult.success("文件上传成功");
            ajax.put("url", url);
            ajax.put("fileName", url);
            ajax.put("newFileName", FileUtils.getName(url));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            log.error("文件上传失败", e);
            return AjaxResult.error("文件上传失败: " + e.getMessage());
        }
    }

    /**
     * 批量上传文件
     */
    @PostMapping("/uploadFiles")
    public AjaxResult uploadFiles(List<MultipartFile> files)
    {
        try
        {
            List<String> urls = new ArrayList<String>();
            List<String> originalFilenames = new ArrayList<String>();
            
            for (MultipartFile file : files)
            {
                // 验证文件
                qiniuUtils.validateFile(file, MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION);
                
                // 上传到七牛云
                String url = qiniuUtils.upload(file);
                urls.add(url);
                originalFilenames.add(file.getOriginalFilename());
            }
            
            AjaxResult ajax = AjaxResult.success("文件批量上传成功");
            ajax.put("urls", StringUtils.join(urls, FILE_DELIMETER));
            ajax.put("urlList", urls);
            ajax.put("originalFilenames", StringUtils.join(originalFilenames, FILE_DELIMETER));
            return ajax;
        }
        catch (Exception e)
        {
            log.error("文件批量上传失败", e);
            return AjaxResult.error("文件批量上传失败: " + e.getMessage());
        }
    }
}

