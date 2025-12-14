const API_URL = "http://localhost:8080/api";
const productContainer = document.getElementById("productList");
const placeOrderBtn = document.getElementById("placeOrderBtn");

console.log("📦 products.js loaded");

// JWT token
const token = localStorage.getItem("token");

// Load existing order from localStorage
let orderItems = JSON.parse(localStorage.getItem("orderItems")) || [];

/* =========================
   Load Products
========================= */
async function loadProducts() {
    console.log("➡️ loadProducts() called");

    try {
        const response = await fetch(`${API_URL}/products`, {
            headers: {
                "Content-Type": "application/json",
                ...(token && { "Authorization": `Bearer ${token}` })
            }
        });

        console.log("📡 Response status:", response.status);

        if (!response.ok) {
            console.error("❌ Failed to load products");
            return;
        }

        const products = await response.json();
        console.log("✅ Products from backend:", products);

        productContainer.innerHTML = "";

        products.forEach(product => {
            const card = document.createElement("div");
            card.className = "product-card";

            card.innerHTML = `
                <h3>${product.name}</h3>
                <p>₹${product.price}</p>
                <p>${product.description ?? ""}</p>

                <input 
                    type="number" 
                    min="1" 
                    value="1" 
                    id="qty-${product.id}"
                    class="qty-input"
                />

                <button class="add-to-order-btn">
                    Add to Order
                </button>
            `;

            card.querySelector(".add-to-order-btn")
                .addEventListener("click", () => addToOrder(product));

            productContainer.appendChild(card);
        });

        console.log("🎉 Products rendered");

    } catch (err) {
        console.error("🔥 Error loading products:", err);
    }
}

/* =========================
   Add To Order
========================= */
function addToOrder(product) {
    const qtyInput = document.getElementById(`qty-${product.id}`);
    const quantity = parseInt(qtyInput.value);

    if (!quantity || quantity <= 0) {
        alert("❌ Invalid quantity");
        return;
    }

    const existing = orderItems.find(item => item.productId === product.id);

    if (existing) {
        existing.quantity += quantity;
    } else {
        orderItems.push({
            productId: product.id,
            name: product.name,
            price: product.price,
            quantity: quantity
        });
    }

    // Save to localStorage
    localStorage.setItem("orderItems", JSON.stringify(orderItems));

    console.log("🛒 Current Order Items:", orderItems);
    alert(`✅ ${product.name} added to order`);
}

/* =========================
   Place Order
========================= */
function placeOrder() {
    if (!token) {
        alert("❌ Please login first");
        return;
    }

    if (orderItems.length === 0) {
        alert("❌ No products selected");
        return;
    }

    // Store order in localStorage and go to orders page
    localStorage.setItem("orderItems", JSON.stringify(orderItems));
    window.location.href = "orders.html";
}

/* =========================
   Event Listeners
========================= */
placeOrderBtn.addEventListener("click", placeOrder);
document.addEventListener("DOMContentLoaded", loadProducts);
