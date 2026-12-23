package com.Tixi.shopapp.domain.model

/**
 * Tasa de IVA del catálogo. Duplica `TAX_RATE = Decimal("0.15")` de
 * `app/domain/entities/product.py` en el backend.
 *
 * Es la ÚNICA constante de negocio duplicada en este cliente, y existe solo
 * porque `OrderOut` no expone un total con impuesto. En todo lo demás (ficha
 * de producto, carrito) usamos el `price_with_tax` que ya calcula el backend
 * — nunca multiplicamos por esta constante si hay un campo del servidor
 * disponible.
 *
 * Si el backend cambia su tasa, hay que cambiarla aquí también: por eso vive
 * en un solo lugar y no repartida por las pantallas.
 */
const val TAX_RATE = 0.15
