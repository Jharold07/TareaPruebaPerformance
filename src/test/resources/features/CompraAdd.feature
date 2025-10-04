@tarea-Automatizacion
  Feature: Compra de productos en Demoblaze
    Como cliente registrado
    Quiero agregar productos y completar la compra
    Para validar que la tienda funciona correctamente
    Scenario Outline: Validar que el usuario realice una compra de manera exitosa
      Given el actor esta en la pagina de inicio
      And selecciona el boton de Login
      When se logea con los datos "<username>" "<password>"
      And anade el producto al carrito de compras
      And confirma que el producto fue anadido al carrito de compras
      And selecciona el boton de carrito de compras
      And selecciona el boton de place Orden
      And completa el formulario de compra "<name>" "<country>" "<city>" "<card>" "<month>" "<year>"
      Then se realiza la compra de forma exitosa
      Examples:
        | username | password | name    | country | city | card          | month | year |
        | Bryam    | hola     | Jharold | peru    | lima | 3214567890123 | 06    | 2025 |

    @PruebaVacio
    Scenario: Validar que el carrito está vacío
      Given el actor esta en la pagina de inicio
      And selecciona el boton de carrito de compras
      Then el sistema muestra que no hay productos en el carrito