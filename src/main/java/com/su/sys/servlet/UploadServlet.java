package com.su.sys.servlet;

import com.su.sys.utils.Constant;
import com.sun.xml.internal.bind.v2.runtime.reflect.opt.Const;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

//处理文件上传的servlet
@WebServlet(name = "uploadServlet",urlPatterns = {"/sys/uploadServlet"})
public class UploadServlet extends HttpServlet {

    //public static final String UPLOAD_DIRECTORY = "d:\\shopFile\\";
    //文件上传处理的方法
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //上传文件信息
        String uploadPath = Constant.UPLOAD_DIRECTORY;
        File uploadDir = new File(uploadPath);
        //System.out.println("hello");
        if(uploadDir.exists()){
            //目录不存在就创建
            uploadDir.mkdir();
        }
        //文件上传的处理
        DiskFileItemFactory factory=new DiskFileItemFactory();
        ServletFileUpload upload=new ServletFileUpload(factory);
        //System.out.println("hello");
        try {
            //通过ServletFIleUplo对上传过来的请求做解析
            //FileItem其实就是客户端表单提交的各个表单域的内容
            List<FileItem> fileItems = upload.parseRequest(req);
            if(fileItems!=null && fileItems.size()>0){
                //说明有表单信息提交
                for (FileItem fileItem : fileItems) {
                    //判断当前获取的信息是否是文件
                    if(!fileItem.isFormField()){
                        //表示获得是文件信息
                        //获取上传文件的名称
                        String fileName = new File(fileItem.getName()).getName();
                        //新上传的文件都需要生成新的文件名称
                        fileName=new Date().getTime()+fileName.substring(fileName.lastIndexOf("."));
                        //获取拼接完整的文件上传的路径
                        String filePath = uploadPath+File.separator+fileName;
                        System.out.println("filePath = " + filePath);
                        //然后把上传的文件上传到磁盘中
                        fileItem.write(new File(filePath));
                        //就需要将生成的文件名，返回给客户端
                        PrintWriter writer = resp.getWriter();
                        writer.write(fileName);
                        writer.flush();
                        //writer.close();
                    }
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
