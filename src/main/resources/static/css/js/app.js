// ========== TOKEN HELPERS ==========
function saveToken(token) { localStorage.setItem("jwtToken", token); }
function getToken() { return localStorage.getItem("jwtToken"); }
function clearToken() { localStorage.removeItem("jwtToken"); }
function isLoggedIn() { return !!getToken(); }

// ========== API WRAPPER ==========
async function apiRequest(url, options = {}) {
    const token = getToken();
    const headers = options.headers || {};
    if (token) headers["Authorization"] = "Bearer " + token;
    if (options.body && !headers["Content-Type"]) headers["Content-Type"] = "application/json";
    options.headers = headers;

    const res = await fetch(url, options);
    if (!res.ok) {
        if (options.method === "DELETE" && (res.status === 204 || res.status === 200)) return;
        let message = `API error ${res.status}`;
        try {
            const data = await res.json();
            if (data && (data.message || data.error)) {
                message += `: ${data.message || data.error}`;
            }
        } catch (_) {}
        throw new Error(message);
    }
    if (res.status === 204) return null;
    const ct = res.headers.get("content-type") || "";
    return ct.includes("application/json") ? res.json() : res.text();
}

// ========== LOGIN ==========
async function handleLogin(e) {
    e.preventDefault();
    const form = e.currentTarget;
    const username = form.querySelector("input[name='username']").value.trim();
    const password = form.querySelector("input[name='password']").value;
    try {
        const data = await apiRequest("/auth/login", {
            method: "POST",
            body: JSON.stringify({ username, password })
        });
        if (!data || !data.token) throw new Error("Token mungon në përgjigje");
        saveToken(data.token);
        alert("Login success!");
        window.location.href = "/admin";
    } catch (err) {
        alert("Login failed: " + err.message);
    }
}

function handleLogout(e) {
    e?.preventDefault?.();
    clearToken();
    alert("Logged out!");
    window.location.href = "/admin/login";
}

// ========== PRODUCTS PAGE ==========
function renderProductsTable(products) {
    const tbody = document.getElementById("productsTbody");
    if (!tbody) return;
    tbody.innerHTML = "";
    (products || []).forEach(p => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
      <td>${p.id ?? ""}</td>
      <td>${p.name ?? ""}</td>
      <td>${p.price ?? ""}</td>
      <td>${p.quantity ?? ""}</td>
      <td>${p.category?.name ?? "-"}</td>
      <td>${p.supplier?.name ?? "-"}</td>
      <td class="text-end">
        <button class="btn btn-sm btn-outline-danger btn-delete" data-id="${p.id}">Delete</button>
      </td>
    `;
        tbody.appendChild(tr);
    });
    tbody.querySelectorAll(".btn-delete").forEach(btn => {
        btn.addEventListener("click", async (e) => {
            const id = e.currentTarget.dataset.id;
            if (!confirm("Delete this product?")) return;
            try {
                await apiRequest(`/api/products/${id}`, { method: "DELETE" });
                await loadProducts();
            } catch (err) {
                alert("Delete failed: " + err.message);
            }
        });
    });
}

async function loadProducts() {
    const products = await apiRequest("/api/products");
    renderProductsTable(products);
}
async function loadCategoriesIntoSelect() {
    const s = document.getElementById("categorySelect");
    if (!s) return;
    s.innerHTML = `<option value="">-- None --</option>`;
    const cats = await apiRequest("/api/categories");
    cats.forEach(c => {
        const opt = document.createElement("option");
        opt.value = c.id;
        opt.textContent = c.name;
        s.appendChild(opt);
    });
}
async function loadSuppliersIntoSelect() {
    const s = document.getElementById("supplierSelect");
    if (!s) return;
    s.innerHTML = `<option value="">-- None --</option>`;
    const sups = await apiRequest("/api/suppliers");
    sups.forEach(u => {
        const opt = document.createElement("option");
        opt.value = u.id;
        opt.textContent = u.name;
        s.appendChild(opt);
    });
}
async function handleCreateProduct(e) {
    e.preventDefault();
    const f = e.currentTarget;
    const payload = {
        name: f.querySelector("[name='name']").value.trim(),
        price: parseFloat(f.querySelector("[name='price']").value),
        quantity: parseInt(f.querySelector("[name='quantity']").value, 10),
        category: f.querySelector("[name='categoryId']").value ? { id: Number(f.querySelector("[name='categoryId']").value) } : null,
        supplier: f.querySelector("[name='supplierId']").value ? { id: Number(f.querySelector("[name='supplierId']").value) } : null
    };
    try {
        await apiRequest("/api/products", { method: "POST", body: JSON.stringify(payload) });
        const modalEl = document.getElementById("productModal");
        const modal = bootstrap.Modal.getInstance(modalEl) || new bootstrap.Modal(modalEl);
        modal.hide();
        f.reset();
        await loadProducts();
    } catch (err) {
        alert("Create failed: " + err.message);
    }
}

// ========== INIT ==========
document.addEventListener("DOMContentLoaded", () => {
    const loginForm = document.getElementById("loginForm");
    if (loginForm) loginForm.addEventListener("submit", handleLogin);

    const logoutBtn = document.getElementById("logoutBtn");
    if (logoutBtn) logoutBtn.addEventListener("click", handleLogout);

    // Products page guard + load
    if (window.location.pathname === "/admin/products") {
        if (!isLoggedIn()) {
            alert("Please login first.");
            window.location.href = "/admin/login";
            return;
        }
        loadCategoriesIntoSelect().catch(console.error);
        loadSuppliersIntoSelect().catch(console.error);
        loadProducts().catch(err => {
            console.error(err);
            alert("Failed loading products. Are you logged in?");
        });
        const pf = document.getElementById("productForm");
        if (pf) pf.addEventListener("submit", handleCreateProduct);
    }
});
