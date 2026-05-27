package com.demoqa.automation.ui;


import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class PaginaTextBox {
    public static   final Target TITULO= Target.the("titulo Text Box").located(By.xpath("//h1[normalize-space()='Text Box']"));
    public static final Target INPUT_FULL_NAME = Target.the("campo Full Name").located(By.id("userName"));
    public static final Target OPCION_CHECK_BOX =Target.the("Opcion Chek Box").located(By.xpath("//span[text()='Check Box']"));
    public  static final Target INPUT_EMAIL=Target.the("Campo Email").located(By.id("userEmail"));
    public static final Target BOTON_SUBMIT=Target.the("Boton Submit").located(By.id("submit"));
    public static final Target INPUT_CURRENT_ADDRESS = Target.the("campo Current Address").located(By.id("currentAddress"));
    public static final Target INPUT_PERMANENT_ADDRESS = Target.the("campo Permanent Address").located(By.id("permanentAddress"));
    public static final Target RESULTADO = Target.the("contenedor de resultados").located(By.id("output"));
    public static final Target FORMULARIO = Target.the("formulario principal").located(By.id("userForm"));

}