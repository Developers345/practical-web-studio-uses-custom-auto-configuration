package com.web.studio.application.beans;

import com.jimage.beans.JImageConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PhotoEditor {

    @Autowired
    private JImageConverter jImageConverter;

    public void convertImage(String location)
    {
         byte[] image = jImageConverter.toJpeg(location);
         String s = new String(image);
        System.out.println(s);
    }
}
