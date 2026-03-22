package com.ruoyi.web.controller.common;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.file.MimeTypeUtils;
import com.ruoyi.common.utils.file.QiniuUtils;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * 文件上传控制器单元测试
 * 
 * @author ruoyi
 */
@RunWith(MockitoJUnitRunner.class)
public class FileUploadControllerTest
{
    @Mock
    private QiniuUtils qiniuUtils;

    @InjectMocks
    private FileUploadController fileUploadController;

    private MultipartFile mockImageFile;
    private MultipartFile mockVideoFile;

    @Before
    public void setUp()
    {
        // 创建模拟的图片文件
        mockImageFile = new MockMultipartFile(
            "file",
            "test.jpg",
            "image/jpeg",
            "test image content".getBytes()
        );

        // 创建模拟的视频文件
        mockVideoFile = new MockMultipartFile(
            "file",
            "test.mp4",
            "video/mp4",
            "test video content".getBytes()
        );
    }

    /**
     * 测试图片上传成功
     */
    @Test
    public void testUploadImage_Success() throws Exception
    {
        // 模拟七牛云返回URL
        String expectedUrl = "http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/29/test123.jpg";
        when(qiniuUtils.upload(any(MultipartFile.class))).thenReturn(expectedUrl);
        doNothing().when(qiniuUtils).validateFile(any(MultipartFile.class), eq(MimeTypeUtils.IMAGE_EXTENSION));

        // 执行上传
        AjaxResult result = fileUploadController.uploadImage(mockImageFile);

        // 验证结果
        assertEquals("返回码应该是200", 200, result.get("code"));
        assertEquals("应该返回正确的URL", expectedUrl, result.get("url"));
        assertEquals("应该返回原始文件名", "test.jpg", result.get("originalFilename"));

        // 验证方法调用
        verify(qiniuUtils, times(1)).validateFile(any(MultipartFile.class), eq(MimeTypeUtils.IMAGE_EXTENSION));
        verify(qiniuUtils, times(1)).upload(any(MultipartFile.class));

        System.out.println("✅ 图片上传测试通过");
        System.out.println("返回结果: " + result);
    }

    /**
     * 测试视频上传成功
     */
    @Test
    public void testUploadVideo_Success() throws Exception
    {
        // 模拟七牛云返回URL
        String expectedUrl = "http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/29/test123.mp4";
        when(qiniuUtils.upload(any(MultipartFile.class))).thenReturn(expectedUrl);
        doNothing().when(qiniuUtils).validateFile(any(MultipartFile.class), eq(MimeTypeUtils.VIDEO_EXTENSION));

        // 执行上传
        AjaxResult result = fileUploadController.uploadVideo(mockVideoFile);

        // 验证结果
        assertEquals("返回码应该是200", 200, result.get("code"));
        assertEquals("应该返回正确的URL", expectedUrl, result.get("url"));

        // 验证方法调用
        verify(qiniuUtils, times(1)).validateFile(any(MultipartFile.class), eq(MimeTypeUtils.VIDEO_EXTENSION));
        verify(qiniuUtils, times(1)).upload(any(MultipartFile.class));

        System.out.println("✅ 视频上传测试通过");
        System.out.println("返回结果: " + result);
    }

    /**
     * 测试批量图片上传成功
     */
    @Test
    public void testUploadImages_Success() throws Exception
    {
        // 准备多个文件
        List<MultipartFile> files = Arrays.asList(
            new MockMultipartFile("file1", "test1.jpg", "image/jpeg", "content1".getBytes()),
            new MockMultipartFile("file2", "test2.jpg", "image/jpeg", "content2".getBytes())
        );

        // 模拟七牛云返回URL
        when(qiniuUtils.upload(any(MultipartFile.class)))
            .thenReturn("http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/29/test1.jpg")
            .thenReturn("http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/29/test2.jpg");
        doNothing().when(qiniuUtils).validateFile(any(MultipartFile.class), eq(MimeTypeUtils.IMAGE_EXTENSION));

        // 执行上传
        AjaxResult result = fileUploadController.uploadImages(files);

        // 验证结果
        assertEquals("返回码应该是200", 200, result.get("code"));
        assertNotNull("应该返回URL列表", result.get("urls"));
        assertNotNull("应该返回urlList", result.get("urlList"));

        // 验证方法调用次数
        verify(qiniuUtils, times(2)).validateFile(any(MultipartFile.class), eq(MimeTypeUtils.IMAGE_EXTENSION));
        verify(qiniuUtils, times(2)).upload(any(MultipartFile.class));

        System.out.println("✅ 批量图片上传测试通过");
        System.out.println("返回结果: " + result);
    }

    /**
     * 测试上传失败 - 文件验证失败
     */
    @Test
    public void testUploadImage_ValidationFailed() throws Exception
    {
        // 模拟验证失败
        doThrow(new RuntimeException("文件大小超出限制"))
            .when(qiniuUtils).validateFile(any(MultipartFile.class), any());

        // 执行上传
        AjaxResult result = fileUploadController.uploadImage(mockImageFile);

        // 验证结果
        assertEquals("返回码应该是500", 500, result.get("code"));
        assertTrue("错误信息应该包含'失败'", result.get("msg").toString().contains("失败"));

        // 验证upload方法没有被调用
        verify(qiniuUtils, never()).upload(any(MultipartFile.class));

        System.out.println("✅ 文件验证失败测试通过");
        System.out.println("错误信息: " + result.get("msg"));
    }

    /**
     * 测试上传失败 - 七牛云上传异常
     */
    @Test
    public void testUploadImage_QiniuException() throws Exception
    {
        // 模拟七牛云上传失败
        doNothing().when(qiniuUtils).validateFile(any(MultipartFile.class), any());
        when(qiniuUtils.upload(any(MultipartFile.class)))
            .thenThrow(new RuntimeException("七牛云上传异常"));

        // 执行上传
        AjaxResult result = fileUploadController.uploadImage(mockImageFile);

        // 验证结果
        assertEquals("返回码应该是500", 500, result.get("code"));
        assertTrue("错误信息应该包含'失败'", result.get("msg").toString().contains("失败"));

        System.out.println("✅ 七牛云上传异常测试通过");
        System.out.println("错误信息: " + result.get("msg"));
    }

    /**
     * 测试通用文件上传
     */
    @Test
    public void testUploadFile_Success() throws Exception
    {
        // 模拟文件
        MultipartFile file = new MockMultipartFile(
            "file",
            "document.pdf",
            "application/pdf",
            "test pdf content".getBytes()
        );

        // 模拟七牛云返回URL
        String expectedUrl = "http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/29/document.pdf";
        when(qiniuUtils.upload(any(MultipartFile.class))).thenReturn(expectedUrl);
        doNothing().when(qiniuUtils).validateFile(any(MultipartFile.class), any());

        // 执行上传
        AjaxResult result = fileUploadController.uploadFile(file);

        // 验证结果
        assertEquals("返回码应该是200", 200, result.get("code"));
        assertEquals("应该返回正确的URL", expectedUrl, result.get("url"));

        System.out.println("✅ 通用文件上传测试通过");
        System.out.println("返回结果: " + result);
    }

    /**
     * 测试媒体文件上传
     */
    @Test
    public void testUploadMedia_Success() throws Exception
    {
        // 模拟七牛云返回URL
        String expectedUrl = "http://qiniuyunltcx.jiuyueyi.top/antifraud/2025/10/29/media.jpg";
        when(qiniuUtils.upload(any(MultipartFile.class))).thenReturn(expectedUrl);
        doNothing().when(qiniuUtils).validateFile(any(MultipartFile.class), eq(MimeTypeUtils.MEDIA_EXTENSION));

        // 执行上传
        AjaxResult result = fileUploadController.uploadMedia(mockImageFile);

        // 验证结果
        assertEquals("返回码应该是200", 200, result.get("code"));
        assertEquals("应该返回正确的URL", expectedUrl, result.get("url"));

        System.out.println("✅ 媒体文件上传测试通过");
        System.out.println("返回结果: " + result);
    }
}

