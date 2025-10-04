@Login
  Feature: Acceso a Demoblaze
    Como usuario registrado
    Quiero iniciar sesión en la plataforma
    Para poder comprar productos

    Scenario Outline: Inicio de sesion de un usuario de forma exitosa
      Given el actor esta en la pagina de inicio
      And selecciona el boton de Login
      When se logea con los datos "<username>" "<password>"
      Then se realiza el login de manera exitosa
      Examples:
        | username   | password  |
        | Jharold007 | asdasd123 |