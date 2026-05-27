Feature: Pruebas de elementos Web - DemoQA

  Scenario: Verificar que el formulario de Text Box es visible al cargar la página
    Given que el usuario navega a la sección Text Box de DemoQA
    When la página termina de cargar completamente
    Then el título de la sección "Text Box" debe estar visible
    And el formulario con los campos de texto debe ser visible en la pantalla


  Scenario: Validar que el botón Check Box del menú lateral es interactuable
    Given que el usuario se encuentra en la página de Elements de DemoQA
    When el menú lateral izquierdo esté completamente cargado
    Then el botón de la opción "Check Box" debe estar visible
    And la opción "Check Box" debe estar disponible para hacer clic

  Scenario: Verificar que el campo de Email está listo para interactuar
    Given que el usuario visualiza el formulario de Text Box
    When revisa los campos de entrada de datos
    Then el campo con el placeholder "name@example.com" debe estar visible
    And el input de Email debe permitir que el usuario haga clic en él


  Scenario: Verificar el estado del botón de Submit
    Given que el usuario se encuentra al final del formulario de Text Box
    When el formulario se despliega en su totalidad
    Then el botón azul "Submit" debe estar visible en la parte inferior
    And el botón "Submit" debe estar habilitado y ser clicable

     #@menu
  Scenario: Validar la aparición del contenedor de resultados tras hacer clic
    Given que el usuario ha completado los campos del formulario Text Box
    When el usuario hace clic en el botón "Submit"
    Then una caja de texto con el resumen de los datos debe volverse visible

