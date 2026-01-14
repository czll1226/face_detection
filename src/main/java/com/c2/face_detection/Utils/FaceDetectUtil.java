package com.c2.face_detection.Utils;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.opencv.opencv_java;
import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.objdetect.CascadeClassifier;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;


public class FaceDetectUtil {

    static {
        // 加载 OpenCV native
        Loader.load(opencv_java.class);
    }

    private static final CascadeClassifier FACE_DETECTOR;

    static {
        try {
            // 关键：从 classpath 拷贝到真实文件
            File modelFile = copyResourceToTempFile(
                    "opencv/haarcascade_frontalface_default.xml"
            );

            FACE_DETECTOR = new CascadeClassifier(modelFile.getAbsolutePath());

            if (FACE_DETECTOR.empty()) {
                throw new RuntimeException("人脸模型加载失败");
            }
        } catch (Exception e) {
            throw new RuntimeException("初始化人脸检测器失败", e);
        }
    }

    public static boolean hasHumanFace(File imageFile) {
        Mat image = Imgcodecs.imread(imageFile.getAbsolutePath());

        if (image.empty()) {
            return false;
        }

        MatOfRect faces = new MatOfRect();
        FACE_DETECTOR.detectMultiScale(image, faces);

        return faces.toArray().length > 0;
    }

    private static File copyResourceToTempFile(String resourcePath) throws Exception {
        InputStream is = FaceDetectUtil.class
                .getClassLoader()
                .getResourceAsStream(resourcePath);

        if (is == null) {
            throw new RuntimeException("模型文件未找到: " + resourcePath);
        }

        File tempFile = File.createTempFile("cascade_", ".xml");
        tempFile.deleteOnExit();

        Files.copy(is, tempFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
        return tempFile;
    }
}
