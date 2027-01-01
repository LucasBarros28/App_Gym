async function carregarAlimentos() {
    const resposta = await fetch("/alimentos");
    const alimentos = await resposta.json();
    const lista = document.getElementById("lista");

    lista.replaceChildren()

    for (const alimento of alimentos) {

        const item = document.createElement("li");

        item.textContent = `${alimento.nome} - ${alimento.kcalPor100g} kcal/100 g`;

        lista.appendChild(item);


    }
}
const form = document.getElementById("form-alimento");
const mensagem = document.getElementById("mensagem");


form.addEventListener("submit", async (evento) => {
    evento.preventDefault();

    mensagem.textContent = "";

    try {
        const nome = document.getElementById("nome").value;

        const calorias = document.getElementById("calorias").value;
        const alimento = {
            nome: nome,
            kcalPor100g: Number(calorias)
        }
        const resposta = await fetch("/alimentos", {
            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(alimento)
        });
        if (resposta.ok) {

            form.reset();

            await carregarAlimentos();

        }else{
            mensagem.textContent = `Erro ao cadastrar: ${resposta.status}`;
        }

    } catch (error) {
        mensagem.textContent = "Não foi possível conectar ao servidor.";
    }

});


carregarAlimentos();
