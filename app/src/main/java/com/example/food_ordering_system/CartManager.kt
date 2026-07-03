import com.example.food_ordering_system.model.CartItem
import com.example.food_ordering_system.model.Food

object CartManager {

    private val cartItems = mutableListOf<CartItem>()

    fun addItem(food: Food) {

        val existing = cartItems.find {
            it.food.name == food.name
        }

        if (existing != null) {
            existing.quantity++
        } else {
            cartItems.add(CartItem(food, 1))
        }
    }

    fun getItems(): List<CartItem> = cartItems

    fun getCount(): Int {
        return cartItems.sumOf { it.quantity }
    }

//    fun getTotalPrice(): Double {
//        return cartItems.sumOf {
//            it.food.price * it.quantity
//        }
//    }

    fun clear() {
        cartItems.clear()
    }

    fun removeItem(cartItem: CartItem) {
        cartItems.remove(cartItem)
    }

    fun updateQuantity(food: Food, quantity: Int) {
        cartItems.find { it.food.name == food.name }?.quantity = quantity
    }
}