package com.ruoyi.common.utils.file;

import com.ruoyi.common.config.QiniuConfig;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

/**
 * 七牛云上传工具类单元测试
 * 
 * @author ruoyi
 */
@RunWith(MockitoJUnitRunner.class)
public class QiniuUtilsTest
{
    @Mock
    private QiniuConfig qiniuConfig;

    @InjectMocks
    private QiniuUtils qiniuUtils;

    @Before
    public void setUp()
    {
        // 模拟七牛云配置
        when(qiniuConfig.getAccessKey()).thenReturn("qLHEjR_e6fJtwCKOxR6S-VTnqqmaPykLINO_tLx-");
        when(qiniuConfig.getSecretKey()).thenReturn("vONjCa4XgzHw98YPoCswuQVDmwIrblgjTS-5VH-4");
        when(qiniuConfig.getBucket()).thenReturn("ltcxproduct");
        when(qiniuConfig.getDomain()).thenReturn("http://qiniuyunltcx.jiuyueyi.top");
        when(qiniuConfig.getPrefix()).thenReturn("antifraud/");
    }

    /**
     * 测试图片上传
     */
    @Test
    public void testUploadImage() throws IOException
    {
        // 创建模拟的图片文件
        byte[] content = "test image content".getBytes();
        MultipartFile file = new MockMultipartFile(
            "file",
            "test.jpg",
            "image/jpeg",
            content
        );

        // 执行上传
        String url = qiniuUtils.upload(file);

        // 验证结果
        assertNotNull("上传URL不应为空", url);
        assertTrue("URL应该包含域名", url.contains(qiniuConfig.getDomain()));
        assertTrue("URL应该包含前缀", url.contains(qiniuConfig.getPrefix()));
        assertTrue("URL应该以.jpg结尾", url.endsWith(".jpg"));

        System.out.println("图片上传成功，URL: " + url);
    }

    /**
     * 测试视频上传
     */
    @Test
    public void testUploadVideo() throws IOException
    {
        // 创建模拟的视频文件
        byte[] content = "test video content".getBytes();
        MultipartFile file = new MockMultipartFile(
            "file",
            "test.mp4",
            "video/mp4",
            content
        );

        // 执行上传
        String url = qiniuUtils.upload(file);

        // 验证结果
        assertNotNull("上传URL不应为空", url);
        assertTrue("URL应该包含域名", url.contains(qiniuConfig.getDomain()));
        assertTrue("URL应该以.mp4结尾", url.endsWith(".mp4"));

        System.out.println("视频上传成功，URL: " + url);
    }

    /**
     * 测试PNG图片上传
     */
    @Test
    public void testUploadPngImage() throws IOException
    {
        // 创建模拟的PNG图片
        byte[] content = "test png content".getBytes();
        MultipartFile file = new MockMultipartFile(
            "file",
            "test.png",
            "image/png",
            content
        );

        // 执行上传
        String url = qiniuUtils.upload(file);

        // 验证结果
        assertNotNull("上传URL不应为空", url);
        assertTrue("URL应该以.png结尾", url.endsWith(".png"));

        System.out.println("PNG图片上传成功，URL: " + url);
    }

    /**
     * 测试文件验证 - 正常图片
     */
    @Test
    public void testValidateFile_ValidImage()
    {
        // 创建合法的图片文件（2MB）
        byte[] content = new byte[2 * 1024 * 1024];
        MultipartFile file = new MockMultipartFile(
            "file",
            "test.jpg",
            "image/jpeg",
            content
        );

        // 应该不抛出异常
        qiniuUtils.validateFile(file, MimeTypeUtils.IMAGE_EXTENSION);
        System.out.println("文件验证通过：图片文件合法");
    }

    /**
     * 测试文件验证 - 文件过大
     */
    @Test(expected = Exception.class)
    public void testValidateFile_FileTooLarge()
    {
        // 创建超大文件（100MB）
        byte[] content = new byte[100 * 1024 * 1024];
        MultipartFile file = new MockMultipartFile(
            "file",
            "large.jpg",
            "image/jpeg",
            content
        );

        // 应该抛出异常
        qiniuUtils.validateFile(file, MimeTypeUtils.IMAGE_EXTENSION);
    }

    /**
     * 测试文件验证 - 文件类型错误
     */
    @Test(expected = Exception.class)
    public void testValidateFile_InvalidType()
    {
        // 创建不支持的文件类型
        byte[] content = "test".getBytes();
        MultipartFile file = new MockMultipartFile(
            "file",
            "test.exe",
            "application/x-msdownload",
            content
        );

        // 应该抛出异常
        qiniuUtils.validateFile(file, MimeTypeUtils.IMAGE_EXTENSION);
    }

    /**
     * 测试字节数组上传
     */
    @Test
    public void testUploadBytes() throws IOException
    {
        // 准备测试数据
        byte[] bytes = "test file content".getBytes();
        String fileName = "test.txt";

        // 执行上传
        String url = qiniuUtils.upload(bytes, fileName);

        // 验证结果
        assertNotNull("上传URL不应为空", url);
        assertTrue("URL应该包含域名", url.contains(qiniuConfig.getDomain()));
        assertTrue("URL应该以.txt结尾", url.endsWith(".txt"));

        System.out.println("字节数组上传成功，URL: " + url);
    }

    /**
     * 测试空文件上传
     */
    @Test
    public void testUploadEmptyFile() throws IOException
    {
        // 创建空文件
        MultipartFile file = new MockMultipartFile(
            "file",
            "empty.jpg",
            "image/jpeg",
            new byte[0]
        );

        // 七牛云实际上可以上传空文件
        String url = qiniuUtils.upload(file);
        assertNotNull("即使是空文件也应该返回URL", url);
        System.out.println("空文件上传成功，URL: " + url);
    }

    /**
     * 测试文件名为null
     */
    @Test(expected = Exception.class)
    public void testUploadNullFileName() throws IOException
    {
        // 创建文件名为null的文件
        MultipartFile file = new MockMultipartFile(
            "file",
            null,
            "image/jpeg",
            "content".getBytes()
        );

        // 应该抛出异常
        qiniuUtils.upload(file);
    }
}

