package com.c2.face_detection.controller;

import com.c2.face_detection.Utils.FaceDetectUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

/*
 *@编辑器>文件和代码模板>include
 */
@RequestMapping("/face")
@RestController
public class FaceDetectionController {
    @PostMapping("/detect")
    public boolean detect(@RequestParam("file") MultipartFile file) throws Exception {
//
        // 临时文件
        File tempFile = File.createTempFile("upload_", ".jpg");
        file.transferTo(tempFile);
//        //替换为检测图片路径
//        File tempFile = new File("src\\main\\java\\com\\c2\\face_detection\\controller\\img_4.png");

        boolean hasFace = FaceDetectUtil.hasHumanFace(tempFile);

        System.out.println("此次检查结果是: "+ hasFace);
        System.out.println("=========================================");
        // 删除临时文件
        boolean delete = tempFile.delete();

        return hasFace;
    }

}
