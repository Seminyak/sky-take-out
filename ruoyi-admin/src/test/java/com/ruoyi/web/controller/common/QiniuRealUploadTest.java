package com.ruoyi.web.controller.common;

import com.ruoyi.common.config.QiniuConfig;
import com.ruoyi.common.utils.file.QiniuUtils;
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
 * 七牛云真实上传测试
 * 这个测试会真实调用七牛云API，需要正确的配置
 * 
 * @author ruoyi
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class QiniuRealUploadTest
{
    @Autowired
    private QiniuUtils qiniuUtils;

    @Autowired
    private QiniuConfig qiniuConfig;

    /**
     * 测试配置是否正确
     */
    @Test
    public void testQiniuConfig()
    {
        System.out.println("=================================");
        System.out.println("七牛云配置检查");
        System.out.println("=================================");
        System.out.println("AccessKey: " + qiniuConfig.getAccessKey());
        System.out.println("SecretKey: " + qiniuConfig.getSecretKey().substring(0, 10) + "...");
        System.out.println("Bucket: " + qiniuConfig.getBucket());
        System.out.println("Domain: " + qiniuConfig.getDomain());
        System.out.println("Prefix: " + qiniuConfig.getPrefix());
        System.out.println("=================================");

        assertNotNull("AccessKey不能为空", qiniuConfig.getAccessKey());
        assertNotNull("SecretKey不能为空", qiniuConfig.getSecretKey());
        assertNotNull("Bucket不能为空", qiniuConfig.getBucket());
        assertNotNull("Domain不能为空", qiniuConfig.getDomain());
    }

    /**
     * 测试真实文本文件上传
     */
    @Test
    public void testRealTextUpload() throws IOException
    {
        System.out.println("\n【真实上传测试1】文本文件上传");
        
        // 创建测试文本
        String content = "这是真实的七牛云上传测试\n";
        content += "测试时间: " + System.currentTimeMillis() + "\n";
        content += "系统: 社区反诈知识普及与线索上报系统\n";
        
        MultipartFile file = new MockMultipartFile(
            "file",
            "test-real-" + System.currentTimeMillis() + ".txt",
            "text/plain",
            content.getBytes("UTF-8")
        );

        System.out.println("准备上传文件: " + file.getOriginalFilename());
        System.out.println("文件大小: " + file.getSize() + " bytes");

        // 真实上传
        long startTime = System.currentTimeMillis();
        String url = qiniuUtils.upload(file);
        long endTime = System.currentTimeMillis();

        // 验证结果
        assertNotNull("上传URL不应为空", url);
        assertTrue("URL应该包含域名", url.contains(qiniuConfig.getDomain()));
        assertTrue("URL应该包含前缀", url.contains(qiniuConfig.getPrefix()));

        System.out.println("✅ 上传成功！");
        System.out.println("上传URL: " + url);
        System.out.println("上传耗时: " + (endTime - startTime) + "ms");
        System.out.println("\n请复制上面的URL到浏览器中访问，验证文件是否真实上传成功！");
    }

    /**
     * 测试真实小图片上传
     */
    @Test
    public void testRealSmallImageUpload() throws IOException
    {
        System.out.println("\n【真实上传测试2】小图片上传");
        
        // 创建一个1x1像素的PNG图片
        byte[] pngData = createSimplePngImage();
        
        MultipartFile file = new MockMultipartFile(
            "file",
            "test-image-" + System.currentTimeMillis() + ".png",
            "image/png",
            pngData
        );

        System.out.println("准备上传图片: " + file.getOriginalFilename());
        System.out.println("图片大小: " + file.getSize() + " bytes");

        // 真实上传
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
        System.out.println("\n请复制上面的URL到浏览器中访问，验证图片是否真实上传成功！");
        System.out.println("如果能看到一个1x1像素的白色图片，说明上传成功！");
    }

    /**
     * 测试字节数组真实上传
     */
    @Test
    public void testRealBytesUpload() throws IOException
    {
        System.out.println("\n【真实上传测试3】字节数组上传");
        
        // 准备测试数据
        long timestamp = System.currentTimeMillis();
        String testData = "字节数组上传测试 - " + timestamp;
        byte[] bytes = testData.getBytes("UTF-8");
        String fileName = "bytes-test-" + timestamp + ".txt";

        System.out.println("准备上传: " + fileName);
        System.out.println("数据内容: " + testData);
        System.out.println("数据大小: " + bytes.length + " bytes");

        // 真实上传
        long startTime = System.currentTimeMillis();
        String url = qiniuUtils.upload(bytes, fileName);
        long endTime = System.currentTimeMillis();

        // 验证结果
        assertNotNull("上传URL不应为空", url);
        assertTrue("URL应该包含域名", url.contains(qiniuConfig.getDomain()));

        System.out.println("✅ 上传成功！");
        System.out.println("上传URL: " + url);
        System.out.println("上传耗时: " + (endTime - startTime) + "ms");
        System.out.println("\n请复制上面的URL到浏览器中访问，应该能看到: " + testData);
    }

    /**
     * 创建简单的1x1像素PNG图片
     */
    private byte[] createSimplePngImage()
    {
        return new byte[] {
            (byte) 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A,
            0x00, 0x00, 0x00, 0x0D, 0x49, 0x48, 0x44, 0x52,
            0x00, 0x00, 0x00, 0x01, 0x00, 0x00, 0x00, 0x01,
            0x08, 0x02, 0x00, 0x00, 0x00, (byte) 0x90, 0x77, 0x53, (byte) 0xDE,
            0x00, 0x00, 0x00, 0x0C, 0x49, 0x44, 0x41, 0x54,
            0x08, (byte) 0xD7, 0x63, (byte) 0xF8, (byte) 0xCF, (byte) 0xC0, 0x00, 0x00,
            0x03, 0x01, 0x01, 0x00, 0x18, (byte) 0xDD, (byte) 0x8D, (byte) 0xB4,
            0x00, 0x00, 0x00, 0x00, 0x49, 0x45, 0x4E, 0x44,
            (byte) 0xAE, 0x42, 0x60, (byte) 0x82
        };
    }
}

