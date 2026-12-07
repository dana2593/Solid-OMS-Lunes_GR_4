# Order Management System – Aplicación de SOLID
## 1. Información del equipo
- Grupo:
- Integrantes:  
- Dana Boada  
- Abigail Espinosa  
- Fabio Gonzales  
- Nicolás Recalde
## 2. Objetivo
Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.
## 3. Aplicación de los principios SOLID
| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP | OrderService mezclaba tres responsabilidades:<br> procesar el pedido<br> generar la factura<br> enviar la confirmación<br>Tenía varias razones para cambiar. | InvoiceGenerator genera la factura<br> OrderNotifier envía la confirmación<br> OrderService solo coordina y delega |  El formato de la factura cambia sin tocar OrderService <br> El mensaje de confirmación cambia sin tocar OrderService <br> Mayor cohesión y pruebas más simples |
| OCP | La clase DiscountCalculator utilizaba estructuras condicionales para determinar el descuento según el tipo de cliente, lo que obligaba a modificar su código cada vez que se incorporaba una nueva política de descuento. | Se implementó el patrón Strategy mediante la interfaz DiscountPolicy y clases independientes para cada descuento. Se incorporó un registro de políticas que permitió agregar el descuento VIP del 20 % sin modificar nuevamente la lógica de cálculo. | Mayor extensibilidad, mantenibilidad y reducción del riesgo de regresiones. Se pueden incorporar nuevas políticas de descuento sin modificar la lógica existente. Se verificó el correcto funcionamiento mediante las ocho pruebas originales y siete adicionales, obteniendo 15 de 15 pruebas exitosas. |
| LSP | La clase base Payment definía el contrato "cobrar el monto completo ahora", pero DeferredPayment devolvía 0, incumpliendo la postcondición. Por ello OrderService usaba instanceof DeferredPayment para tratar ese tipo concreto de forma especial. | Se convirtió Payment en una interfaz con un contrato coherente para todas las modalidades: dado un monto positivo, devuelve lo cobrado inmediatamente, dentro de 0 ≤ cobrado ≤ monto. CreditCardPayment cobra el total y DeferredPayment cobra 0, ambas cumpliendo el contrato. Se eliminó instanceof y OrderService invoca payment.pay(amount) de forma polimórfica. | Cualquier modalidad de pago puede sustituir a otra sin que OrderService conozca el tipo concreto. Nuevas modalidades se agregan sin modificar OrderService. Se conservan las reglas de negocio (inmediato 9500, diferido 0). Verificado con LiskovSubstitutionTest (10 de 10) y las 8 pruebas originales. |
| ISP | NotificationService exigía envío de correo, SMS y notificaciones push aunque el consumidor de pedidos solo necesitaba enviar correo. EmailNotification implementaba SMS y push lanzando UnsupportedOperationException, por lo que exponía operaciones que no soportaba. | NotificationService quedó limitada al método sendEmail. EmailNotification implementa únicamente esa capacidad y OrderService utiliza la abstracción para enviar la confirmación del pedido. | Los consumidores dependen solo de las operaciones que requieren; la implementación de correo ya no ofrece métodos que fallan al invocarse. Se reduce el acoplamiento y se facilita agregar canales separados cuando existan consumidores que los necesiten. |
| DIP | OrderService creaba directamente MemoryOrderRepository y dependía de una implementación concreta. | Se creó la interfaz OrderRepository; OrderService la recibe por constructor y Main decide cuál usar. | El almacenamiento se puede cambiar sin modificar la lógica de procesamiento. Verificado con DependencyInversionTest. |
## 4. Verificación funcional
| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | |
| Ocho pruebas de regresión originales | |
| Descuento VIP del 20 % | |
| Pago inmediato y diferido | |
| Generación de facturas y notificaciones | |
| Funcionamiento con un repositorio alternativo | |
## 5. Conclusión grupal
Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.
Máximo 100 palabras.
## 6. Instrucciones de ejecución
Consultar el archivo GUIA_EJECUCION.md.
Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
