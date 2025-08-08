/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import model.BEAN.CarsBEAN;
import model.DAO.CarsDAO;

/**
 *
 * @author Luan
 */
@WebServlet(urlPatterns = {"/createCars"})
@MultipartConfig
public class CreateCarsController extends HttpServlet {
    
    CarsBEAN objCars = new CarsBEAN();
    CarsDAO carsDao = new CarsDAO();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
       
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();
        if(action.equals("/createCars")){
            createCars(request, response);
        }
            
    }
    
    protected void createCars(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        PrintWriter out = response.getWriter();
        Part filePart = request.getPart("photo");
        InputStream inputStream = filePart.getInputStream();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int bytesRead = -1;
        while ((bytesRead = inputStream.read(buffer)) != -1){
            outputStream.write(buffer,0, bytesRead);
        }
        byte[] photoBytes = outputStream.toByteArray();
        objCars.setNameCars(request.getParameter("name"));
        objCars.setPrice(Float.parseFloat(request.getParameter("price")));
        objCars.setColor(request.getParameter("color"));
        objCars.setFkMark(Integer.parseInt(request.getParameter("mark")));
        objCars.setKilometers(Integer.parseInt(request.getParameter("kilometers")));
        objCars.setPlate(request.getParameter("plate"));
        objCars.setPhoto(photoBytes);
        carsDao.create(objCars);
    }
        


}
