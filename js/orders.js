const token = localStorage.getItem("token");
const ordersList = document.getElementById("ordersList");

async function loadOrders() {
    try {
        const res = await fetch("http://localhost:8080/api/orders", {
            headers: {
                "Authorization": `Bearer ${token}`
            }
        });

        if (!res.ok) {
            throw new Error("Failed to load orders");
        }

        const orders = await res.json();
        ordersList.innerHTML = "";

        if (orders.length === 0) {
            ordersList.innerHTML = "<p>No orders found.</p>";
            return;
        }

        orders.forEach(order => {
            const div = document.createElement("div");
            div.classList.add("product-card");

            div.innerHTML = `
                <h3>Order ID: ${order.orderId}</h3>
                <p>Status: ${order.status}</p>
                <p>Order Date: ${new Date(order.orderDate).toLocaleString()}</p>

                <ul>
                    ${order.items.map(item => `
                        <li>
                            ${item.productName} — Qty: ${item.quantity}
                        </li>
                    `).join("")}
                </ul>
            `;

            ordersList.appendChild(div);
        });

    } catch (err) {
        console.error(err);
        ordersList.innerHTML = "<p>Error loading orders.</p>";
    }
}

loadOrders();
