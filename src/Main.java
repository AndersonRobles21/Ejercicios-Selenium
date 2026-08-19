import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.awt.*;
import java.util.List;


public class Main {
    public static void main(String[] args) {
       /* WebDriver dr = new ChromeDriver();
         dr.get("https://the-internet.herokuapp.com/");
         WebElement linkC = dr.findElement(By.linkText("Checkboxes"));
         linkC.click();
        WebElement casilla = dr.findElement(By.cssSelector("Input[type='checkbox']"));
        if(casilla.isSelected()) {
            System.out.println("Esta seleccionda");
        }
        else{
        System.out.println("No esta selecionada");
        casilla.click();
            System.out.println("Casilla selecionada");
    }

        WebDriver ip = new ChromeDriver();
        ip.get("https://the-internet.herokuapp.com/dropdown");
        /*
        WebElement cajita = ip.findElement(By.tagName("input"));
        cajita.sendKeys("8500");

        String n1  = cajita.getAttribute("value");
        Integer number1 = Integer.parseInt(n1);

        if (number1 == 8500) {
            System.out.println("El valor es el mismo osea valido");
        }else{
            System.out.println("el valor es otro");
        }
    WebElement lista = ip.findElement(By.tagName("select"));
        Select select = new Select(lista);
        select.selectByContainsVisibleText("Option 2");
        String listaSeleccion = select.getFirstSelectedOption().getText();
        System.out.println("Opcion selecionda:  " + listaSeleccion);
        if (listaSeleccion.contains("Option 2")){
            System.out.println("Prueba exitosa");
        }else {
            System.out.println("Prueba faliida");
        }

        //driver.quit();

        WebDriver dr = new ChromeDriver();
        dr .get("https://practicetestautomation.com/practice-test-login/");
        WebElement inName = dr.findElement(By.id("username"));
        inName.sendKeys("student");
        WebElement inPass  = dr.findElement(By.id("password"));
        inPass.sendKeys("Password123");
        WebElement button = dr.findElement(By.id("submit"));
        button.click();


        //String resultado = dr.findElement(By.tagName("h1")).getText();
       String url = dr.getCurrentUrl();
        System.out.println(url);
        if(url.contains("https://practicetestautomation.com/logged-in-successfully/"))
        {
            System.out.println("la prueba es correcta");
        }
        else{
            System.out.println("prueba fallida");
        }
*/
     //Ejercicio1
        /*
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com ");
        String titulo = driver.getTitle();
        System.out.println("Titulo de la pagina; "+ titulo);
        if (titulo.contains("Example")){
            System.out.println("Prueba exitosa");
        }else{
            System.out.println("Prueba fallida");
        }

*/

        //Ejercicio 2
  /*      WebDriver driver = new ChromeDriver();
        driver.get("https://example.com ");
        WebElement encabezado = driver.findElement(By.tagName("h1"));
        String texto = encabezado.getText();
        System.out.println("Texto encontrado; " + texto);

        if (texto.equals("Example Domain")){
            System.out.println("Prueba exitosa");
        }else{
            System.out.println("Prueba fallida");
        }
*/
      //Ejercicio3
/*
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/ ");

        WebElement enlace = driver.findElement(By.linkText("Inputs"));
        enlace.click();

        WebElement encabezado = driver.findElement(By.tagName("h3"));
        String texto = encabezado.getText();
        System.out.println("Encabezado; "+ texto);

        if (texto.equals("Inputs")){
            System.out.println("Prueba exitosaa");
        }else {
            System.out.println("Prueba fallida");
        }
*/

        //Ejercicio 4
        /*
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/ ");
        WebElement enlace = driver.findElement(By.partialLinkText("Drop"));
        enlace.click();
        WebElement encabezado = driver.findElement(By.tagName("h3"));
        String texto = encabezado.getText();
        System.out.println("Encabezado; "+ texto);
        if (texto.equals("Drag and Drop")){
            System.out.println("Prueba Exitosa");
        }else{
            System.out.println("Prueba faliida");
        }
*/

//Ejercicio 5
        /*
        WebDriver dirver = new ChromeDriver();
        dirver.get("https://the-internet.herokuapp.com/inputs ");
        WebElement campo = dirver.findElement(By.tagName("Input"));
        campo.sendKeys("50");
        String valor = campo.getAttribute("value");
        System.out.println("Valor ingresado: "+ valor);
        if (valor.equals("50")){
            System.out.printf("Prueba exitosa");
        }else {
            System.out.println("Prueba fallida");
        }
*/
//Ejercicio 6
        /*
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/inputs ");
        WebElement campo = driver.findElement(By.tagName("input"));
        campo.sendKeys("20");
        String primervalor = campo.getAttribute("value");
        System.out.println("Primer valor: " + primervalor);
        campo.clear();
        campo.sendKeys("35");
        String segundoValor = campo.getAttribute("value");
        System.out.println("Segundo valor: " + segundoValor);
        if (segundoValor.equals("35")) {
            System.out.println("PRUEBA EXITOSA");
        } else {
            System.out.println("PRUEBA FALLIDA");
        }

*/
        //Ejercicio 7
        /*
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/checkboxes ");
        List<WebElement> casillas= driver.findElements(By.cssSelector("input[type='checkbox']"));
        casillas.get(0).click();
        if (casillas.get(0).isSelected()){
            System.out.println("casillas selecionadas");
        }else {
            System.out.println("Casilla no selecionada");
        }
*/
        //Ejercicio 8
        /*
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/checkboxes ");
        List<WebElement> casillas = driver.findElements(By.cssSelector("input[type='checkbox']"));
        WebElement segundacasilla = casillas.get(1);
        if (segundacasilla.isSelected()){
            segundacasilla.click();
        }
        if (!segundacasilla.isSelected()){
            System.out.println("La segunda casilla esta desmarcada");
        }else {
            System.out.println("La segunda casilla sigue selecionada");
        }
        */

        //Ejercicio 9
        /*
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dropdown");
        WebElement elemento = driver.findElement(By.id("dropdown"));
        Select lista = new Select(elemento);
        lista.selectByVisibleText("Option 1");
        WebElement opcionSeleccionada = lista.getFirstSelectedOption();
        String texto = opcionSeleccionada.getText();
        System.out.println("Opción seleccionada: " + texto);
        if (texto.equals("Option 1")) {
            System.out.println("Prueba exitosa");
        } else {
            System.out.println("Prueba fallida");
        }

         */
        //Ejercicio 10
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        WebElement usuario = driver.findElement(By.id("username"));
        usuario.sendKeys("incorrecto");
        WebElement contrasena = driver.findElement(By.id("password"));
        contrasena.sendKeys("Password123");
        WebElement boton = driver.findElement(By.id("submit"));
        boton.click();
        WebElement mensaje = driver.findElement(By.id("error"));
        String texto = mensaje.getText();
        System.out.println("Mensaje: " + texto);
        if (texto.contains("Your username is invalid!")) {
            System.out.println("Prueba exitosa: El inicio de sesión fue rechazado.");
        } else {
            System.out.println("Prueba faliida");
        }
    }

}


