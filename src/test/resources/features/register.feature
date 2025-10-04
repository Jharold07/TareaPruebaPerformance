@Register
  Feature: Registro en Demoblaze
    Como nuevo visitante
    Quiero registrarme en la tienda
    Para poder iniciar sesión posteriormente

    Scenario Outline: Registrar un usuario con datos validos de forma exitosa
      Given el actor esta en la pagina de inicio
      And selecciona el boton de registrarse
      When se registra ingresando "<username>" "<password>"
      Then se realiza el resgistro de manera exitosa
      Examples:
        | username   | password  |
        | Jharold007 | asdasd123 |