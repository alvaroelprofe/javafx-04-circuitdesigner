# CircuitDesigner · Editor de circuitos

## Enunciado
Editar un circuito cerrado de puntos en un plano local. Cada unidad del mundo equivale a un metro. El modelo y las operaciones de archivo están disponibles en la base; se trabaja especialmente Canvas y transformaciones.

## Requisitos obligatorios
1. Clic izquierdo añade un punto o selecciona uno próximo; arrastrar lo mueve.
2. Clic derecho o Supr elimina el punto seleccionado.
3. Rueda: zoom centrado en cursor; botón central: pan; mostrar escala.
4. Calcular longitud cerrada, mostrar distancias de tramos y gráfico de barras.
5. Guardar/cargar CSV de puntos; importación validada en Task, progreso y cancelación.
6. Ctrl+Z/Ctrl+Y deshacen y rehacen edición (un arrastre cuenta una vez).

## Pruebas de aceptación
- [ ] El punto bajo el cursor no se desplaza al hacer zoom.
- [ ] Un clic tras pan selecciona la posición correcta en mundo.
- [ ] Cuadrado de lado 100: longitud 400 m.
- [ ] Un CSV inválido deja intacto el circuito anterior.
- [ ] Deshacer un arrastre restaura la posición previa; rehacer la recupera.

## Ampliaciones voluntarias
- Ajuste a rejilla, exportar PNG, perfiles de altitud.

## Rúbrica (10 puntos)
- Canvas y geometría 2
- Ratón y transformaciones 3
- Persistencia y concurrencia 2
- Undo/redo y teclado 2
- Gráfico, pruebas y README 1

## Entrega
Código Maven, README con controles y decisiones, capturas y pruebas. No se evalúa el aspecto visual por encima del funcionamiento.

## Ejecución
JDK 21 y Maven. Abrir la carpeta en NetBeans. `mvn clean javafx:run` y `mvn clean test`. Los TODO del punto de partida están sin implementar deliberadamente.

Para evitar confundir un archivo JAR con una aplicación autónoma, consulta DISTRIBUCION.md del repositorio de ejemplos. La CI verifica compilación y tests de modelo, no interacción gráfica.
