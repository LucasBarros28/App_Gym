async function carregarAlimentos() {
    const resposta = await fetch("/alimentos");
    const alimentos = await resposta.json();
    const lista = document.getElementById("lista");

    for (const alimento of alimentos) {

        const item = document.createElement("li");

        item.textContent = `${alimento.nome} - ${alimento.kcalPor100g} kcal/100 g`;

        lista.appendChild(item);

    }
}
carregarAlimentos();