const API_URL = "http://localhost:8080";

window.onload = () => {
    carregarClientes();
    carregarPedidos();
};

async function carregarClientes() {
    try {
        const inputBusca = document.getElementById("buscaNome");
        if (inputBusca) inputBusca.value = "";

        const resposta = await fetch(`${API_URL}/clientes`);
        const clientes = await resposta.json();

        const lista = document.getElementById("listaClientes");
        const select = document.getElementById("selectCliente");

        lista.innerHTML = "";
        select.innerHTML = '<option value="">Selecione um Cliente...</option>';

        clientes.forEach(cliente => {
            const li = document.createElement("li");
            li.innerHTML = `<strong>ID ${cliente.id}: ${cliente.nome}</strong> <span>📧 ${cliente.email}</span>`;
            lista.appendChild(li);

            const option = document.createElement("option");
            option.value = cliente.id;
            option.textContent = cliente.nome;
            select.appendChild(option);
        });
    } catch (erro) {
        console.error(erro);
    }
}

async function buscarCliente() {
    const nomeBusca = document.getElementById("buscaNome").value;

    if (!nomeBusca) {
        alert("⚠️ Digite um nome para buscar!");
        return;
    }

    try {
        const resposta = await fetch(`${API_URL}/clientes/buscar?nome=${nomeBusca}`);
        const clientes = await resposta.json();

        const lista = document.getElementById("listaClientes");
        lista.innerHTML = "";

        if (clientes.length === 0) {
            lista.innerHTML = "<li>Nenhum cliente encontrado com esse nome.</li>";
            return;
        }

        clientes.forEach(cliente => {
            const li = document.createElement("li");
            li.innerHTML = `<strong>ID ${cliente.id}: ${cliente.nome}</strong> <span>📧 ${cliente.email}</span>`;
            lista.appendChild(li);
        });
    } catch (erro) {
        console.error(erro);
    }
}

async function cadastrarCliente() {
    const nome = document.getElementById("nomeCliente").value;
    const email = document.getElementById("emailCliente").value;

    if (!nome || !email) {
        alert("⚠️ Por favor, preencha o nome e o email do cliente!");
        return;
    }

    const cliente = { nome, email };

    try {
        const resposta = await fetch(`${API_URL}/clientes`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(cliente)
        });

        if (resposta.ok) {
            alert("✨ Cliente cadastrado com sucesso!");
            document.getElementById("nomeCliente").value = "";
            document.getElementById("emailCliente").value = "";
            carregarClientes();
        } else {
            alert("❌ Erro ao cadastrar cliente.");
        }
    } catch (erro) {
        console.error(erro);
    }
}

async function carregarPedidos() {
    try {
        const resposta = await fetch(`${API_URL}/pedidos`);
        const pedidos = await resposta.json();

        const lista = document.getElementById("listaPedidos");
        lista.innerHTML = "";

        pedidos.forEach(pedido => {
            const dataFormatada = new Date(pedido.dataPedido).toLocaleString('pt-BR');
            const li = document.createElement("li");
            li.innerHTML = `
                <strong>🛒 ${pedido.descricao}</strong>
                <span>💰 Valor: R$ ${pedido.valorTotal.toFixed(2)}</span>
                <span style="font-size: 0.8rem; color: #888;">📅 ${dataFormatada} | Cliente ID: ${pedido.clienteId}</span>
            `;
            lista.appendChild(li);
        });
    } catch (erro) {
        console.error(erro);
    }
}

async function cadastrarPedido() {
    const clienteId = document.getElementById("selectCliente").value;
    const descricao = document.getElementById("descricaoPedido").value;
    const valorTotal = document.getElementById("valorPedido").value;

    if (!clienteId || !descricao || !valorTotal || valorTotal <= 0) {
        alert("⚠️ Por favor, preencha todos os campos corretamente.");
        return;
    }

    const pedido = {
        descricao: descricao,
        valorTotal: parseFloat(valorTotal),
        clienteId: parseInt(clienteId)
    };

    try {
        const resposta = await fetch(`${API_URL}/pedidos`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(pedido)
        });

        if (resposta.ok) {
            alert("☕ Pedido anotado com sucesso!");
            document.getElementById("descricaoPedido").value = "";
            document.getElementById("valorPedido").value = "";
            document.getElementById("selectCliente").value = "";
            carregarPedidos();
        } else {
            alert("❌ Erro ao anotar pedido.");
        }
    } catch (erro) {
        console.error(erro);
    }
}