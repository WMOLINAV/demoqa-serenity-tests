@nuevo
Feature: Validaciones de la sección Text Box en DemoQA

  Scenario: Verificar visibilidad del formulario Text Box al cargar la página
    Given que el usuario navega a la sección Text Box V2 de DemoQA
    When la página finaliza su carga v2
    Then el título Text Box y el formulario principal deben estar visibles v2


  Scenario: Validar interacción con la opción Check Box del menú lateral
    Given que el usuario se encuentra en la página Elements de DemoQA v2
    When el menú lateral termina de cargar v2
    Then la opción Check Box debe estar visible y disponible para hacer clic v2

  Scenario: Verificar disponibilidad del campo Email
    Given que el usuario visualiza el formulario Text Box
    When inspecciona los campos de ingreso de información
    Then el campo Email con placeholder name@example.com debe estar visible y habilitado para interactuar

 Scenario: Verificar disponibilidad del botón Submit
  Given que el usuario se encuentra en el formulario Text Box
    When el formulario se muestra completamente
    Then el botón Submit debe estar visible y habilitado para hacer clic
  #@menu
  Scenario: Validar visualización del contenedor de resultados
    Given que el usuario se encuentra en la página Text Box v2
    When el usuario completa el formulario
    And hace clic en el botón Submit
    Then el contenedor con el resumen de la información ingresada debe mostrarse visible
