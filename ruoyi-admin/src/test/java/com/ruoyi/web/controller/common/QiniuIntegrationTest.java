package com.ruoyi.web.controller.common;

import com.ruoyi.common.config.QiniuConfig;
import com.ruoyi.common.utils.file.QiniuUtils;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import static org.junit.Assert.*;

/**
 * 七牛云集成测试
 * 这个测试会真实调用七牛云API，请确保配置正确
 * 
 * @author ruoyi
 */
@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class QiniuIntegrationTest
{
    @Autowired
    private QiniuUtils qiniuUtils;

    @Autowired
    private QiniuConfig qiniuConfig;

    @Before
    public void setUp()
    {
        System.out.println("=================================");
        System.out.println("七牛云集成测试");
        System.out.println("=================================");
        System.out.println("AccessKey: " + qiniuConfig.getAccessKey());
        System.out.println("Bucket: " + qiniuConfig.getBucket());
        System.out.println("Domain: " + qiniuConfig.getDomain());
        System.out.println("Prefix: " + qiniuConfig.getPrefix());
        System.out.println("=================================");
    }

    /**
     * 测试真实图片上传到七牛云
     */
    @Test
    public void testRealImageUpload() throws IOException
    {
        System.out.println("\n【测试1】真实图片上传");
        
        // 创建测试图片（1x1像素的PNG）
        byte[] pngData = createSimplePngImage();
        MultipartFile file = new MockMultipartFile(
            "file",
            "test-" + System.currentTimeMillis() + ".png",
            "image/png",
            pngData
        );

        System.out.println("文件名: " + file.getOriginalFilename());
        System.out.println("文件大小: " + file.getSize() + " bytes");

        // 执行上传
        long startTime = System.currentTimeMillis();
        String url = qiniuUtils.upload(file);
        long endTime = System.currentTimeMillis();

        // 验证结果
        assertNotNull("上传URL不应为空", url);
        assertTrue("URL应该包含域名", url.contains(qiniuConfig.getDomain()));
        assertTrue("URL应该以.png结尾", url.endsWith(".png"));

        System.out.println("✅ 上传成功！");
        System.out.println("上传URL: " + url);
        System.out.println("上传耗时: " + (endTime - startTime) + "ms");
        System.out.println("请在浏览器中访问该URL验证: " + url);
    }

    /**
     * 测试真实文本文件上传
     */
    @Test
    public void testRealTextFileUpload() throws IOException
    {
        System.out.println("\n【测试2】真实文本文件上传");
        
        // 创建测试文本文件
        String content = "这是七牛云上传测试文件\n";
        content += "测试时间: " + System.currentTimeMillis() + "\n";
        content += "系统: 社区反诈知识普及与线索上报系统\n";
        
        MultipartFile file = new MockMultipartFile(
            "file",
            "test-" + System.currentTimeMillis() + ".txt",
            "text/plain",
            content.getBytes("UTF-8")
        );

        System.out.println("文件名: " + file.getOriginalFilename());
        System.out.println("文件内容:\n" + content);

        // 执行上传
        long startTime = System.currentTimeMillis();
        String url = qiniuUtils.upload(file);
        long endTime = System.currentTimeMillis();

        // 验证结果
        assertNotNull("上传URL不应为空", url);
        assertTrue("URL应该包含域名", url.contains(qiniuConfig.getDomain()));
        assertTrue("URL应该以.txt结尾", url.endsWith(".txt"));

        System.out.println("✅ 上传成功！");
        System.out.println("上传URL: " + url);
        System.out.println("上传耗时: " + (endTime - startTime) + "ms");
    }

    /**
     * 测试字节数组上传
     */
    @Test
    public void testRealBytesUpload() throws IOException
    {
        System.out.println("\n【测试3】字节数组上传");
        
        // 准备测试数据
        String testData = "Hello Qiniu Cloud! 测试数据: " + System.currentTimeMillis();
        byte[] bytes = testData.getBytes("UTF-8");
        String fileName = "bytes-test-" + System.currentTimeMillis() + ".txt";

        System.out.println("数据大小: " + bytes.length + " bytes");
        System.out.println("文件名: " + fileName);

        // 执行上传
        long startTime = System.currentTimeMillis();
        String url = qiniuUtils.upload(bytes, fileName);
        long endTime = System.currentTimeMillis();

        // 验证结果
        assertNotNull("上传URL不应为空", url);
        assertTrue("URL应该包含文件名", url.contains(".txt"));

        System.out.println("✅ 上传成功！");
        System.out.println("上传URL: " + url);
        System.out.println("上传耗时: " + (endTime - startTime) + "ms");
    }

    /**
     * 测试多个文件连续上传
     */
    @Test
    public void testMultipleUploads() throws IOException
    {
        System.out.println("\n【测试4】多个文件连续上传");
        
        int fileCount = 3;
        long totalTime = 0;

        for (int i = 1; i <= fileCount; i++)
        {
            String content = "测试文件 #" + i + "\n时间: " + System.currentTimeMillis();
            MultipartFile file = new MockMultipartFile(
                "file",
                "multi-test-" + i + ".txt",
                "text/plain",
                content.getBytes("UTF-8")
            );

            long startTime = System.currentTimeMillis();
            String url = qiniuUtils.upload(file);
            long endTime = System.currentTimeMillis();
            long uploadTime = endTime - startTime;
            totalTime += uploadTime;

            assertNotNull("第" + i + "个文件上传URL不应为空", url);
            
            System.out.println("文件 " + i + "/" + fileCount + " 上传成功");
            System.out.println("  URL: " + url);
            System.out.println("  耗时: " + uploadTime + "ms");
        }

        System.out.println("✅ 所有文件上传成功！");
        System.out.println("总耗时: " + totalTime + "ms");
        System.out.println("平均耗时: " + (totalTime / fileCount) + "ms");
    }

    /**
     * 创建简单的PNG图片（1x1像素）
     */
    private byte[] createSimplePngImage()
    {
        // PNG文件头 + IHDR + IDAT + IEND
        return new byte[] {
            (byte) 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A, // PNG signature
            0x00, 0x00, 0x00, 0x0D, 0x49, 0x48, 0x44, 0x52, // IHDR chunk
            0x00, 0x00, 0x00, 0x01, 0x00, 0x00, 0x00, 0x01, // width=1, height=1
            0x08, 0x02, 0x00, 0x00, 0x00, (byte) 0x90, 0x77, 0x53, (byte) 0xDE,
            0x00, 0x00, 0x00, 0x0C, 0x49, 0x44, 0x41, 0x54, // IDAT chunk
            0x08, (byte) 0xD7, 0x63, (byte) 0xF8, (byte) 0xCF, (byte) 0xC0, 0x00, 0x00,
            0x03, 0x01, 0x01, 0x00, 0x18, (byte) 0xDD, (byte) 0x8D, (byte) 0xB4,
            0x00, 0x00, 0x00, 0x00, 0x49, 0x45, 0x4E, 0x44, // IEND chunk
            (byte) 0xAE, 0x42, 0x60, (byte) 0x82
        };
    }

    /**
     * 性能测试 - 测试不同大小文件的上传性能
     */
    @Test
    public void testPerformance() throws IOException
    {
        System.out.println("\n【测试5】性能测试");
        
        // 测试不同大小的文件
        int[] fileSizes = {1024, 10 * 1024, 100 * 1024, 1024 * 1024}; // 1KB, 10KB, 100KB, 1MB
        String[] sizeNames = {"1KB", "10KB", "100KB", "1MB"};

        System.out.println("文件大小\t上传时间\t速度");
        System.out.println("----------------------------------------");

        for (int i = 0; i < fileSizes.length; i++)
        {
            byte[] content = new byte[fileSizes[i]];
            // 填充一些数据
            for (int j = 0; j < content.length; j++)
            {
                content[j] = (byte) (j % 256);
            }

            MultipartFile file = new MockMultipartFile(
                "file",
                "perf-test-" + sizeNames[i] + ".bin",
                "application/octet-stream",
                content
            );

            long startTime = System.currentTimeMillis();
            String url = qiniuUtils.upload(file);
            long endTime = System.currentTimeMillis();
            long uploadTime = endTime - startTime;

            assertNotNull("上传URL不应为空", url);

            double speed = (fileSizes[i] / 1024.0) / (uploadTime / 1000.0); // KB/s
            System.out.printf("%s\t\t%dms\t\t%.2f KB/s\n", sizeNames[i], uploadTime, speed);
        }

        System.out.println("✅ 性能测试完成！");
    }
}

