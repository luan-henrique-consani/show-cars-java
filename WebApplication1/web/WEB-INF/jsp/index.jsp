<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Teste de Form</title>
    </head>

    <body>
        <form action="createCars" enctype="multipart/form-data" method="post">
            <div>
                <label for="name_car">Nome do carro: </label>
                <input type="text" name="name">
            </div>
            <div>
                <label for="price">Preço do carro: </label>
                <input type="number" name="price">
            </div>
            <div>
                <label for="color">Cor do carro: </label>
                <input type="text" name="color">
            </div>
            <div>
                <label for="mark">Marca do carro: </label>
                <input type="number" name="mark">
            </div>
            <div>
                <label for="kilometers">Quilometragem do carro: </label>
                <input type="number" name="kilometers">
            </div>
            <div>
                <label for="plate">Placa do carro: </label> 
                <input type="text" name="plate">               
            </div>
            <div>
                <label for="photo">Fotos do carro: </label>
                <input type="file" name="photo">
            </div>
            <input type="submit" value="Enviar">
        </form>
    </body>
</html>
