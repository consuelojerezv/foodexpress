import foodexpress.Comida
import foodexpress.Bebida
import foodexpress.Producto
import foodexpress.GestorPedido
import foodexpress.EstadoPedido

fun main() {
    println("=== FoodExpress ===")

    val burger = Comida ("Hamburguesa Clasica", 8000, premium=false)
    val salmon = Comida ("Salmon Grillado", 15000, premium = true)
    val coca = Bebida ("CocaCola", 1500, "Mediano")

    val lista: List<Producto> = listOf (burger,salmon, coca)

    println("\nCatálogo disponible:")
    for (i in lista.indices) {
        println("${i + 1}. ${lista[i].descripcion()}")
    }
    val productosSeleccionados = listOf(burger, coca)

    println("\nSeleccionados para el pedido:")
    for (p in productosSeleccionados) {
        println("- ${p.descripcion()}")
    }
    val subtotal = GestorPedido.calcularSubtotal(productosSeleccionados)

    GestorPedido.procesarPedidoAsync(productosSeleccionados)

    println("\n=== RESUMEN DEL PEDIDO===")
    println("Subtotal: $$subtotal")
    println("Estado final: ${EstadoPedido.ListoEntrega::class.simpleName}")
}
