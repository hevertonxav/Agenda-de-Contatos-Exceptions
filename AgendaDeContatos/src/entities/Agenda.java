package entities;

import exceptions.AgendaCheiaException;
import exceptions.ContatoNaoExisteException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Agenda {

    private List<Contato> contatos = new ArrayList<>();
    private static final int CAPACIDADE_MAXIMA = 5;

    public Agenda() {
    }

    public List<Contato> getContatos() {
        return contatos;
    }


    public void verificarEspaco(){

        boolean temEspaco = false;

        if(contatos.size() < CAPACIDADE_MAXIMA){
            temEspaco = true;
            return;
        }
        throw new AgendaCheiaException("agenda cheia, não é possível adicionar mais um contato.");
    }

    public void adicionarContato(Contato contato){
            contatos.add(contato);
            contato.adicionarIdContato(contatos.size());
            System.out.println(contato.getNome() + " foi adicionado na agenda");
    }

    //Esse método busca busca mais de um contato quando esse tem vários com mesmo nome e
    //também busca contato digitando apenas o nome inicial.
    public String buscarContatosPorNome(String nome) {
        String encontrados = contatos.stream()
                .filter(c -> c.getNome().toLowerCase().contains(nome.toLowerCase()))
                .map(c -> "Id: " + c.getId() + " Nome: " + c.getNome() +
                        " Telefone: " + c.getTelefone() + " E-mail: " + c.getEmail())
                .collect(Collectors.joining("\n"));

        if (encontrados.isEmpty()) {
            throw new ContatoNaoExisteException( "contato inexistente.");
        }

        return encontrados;
    }

    public void removerContatoPorId (int id){
        //buscar o id do contato
        Optional<Contato> idEncontrado = contatos.stream().filter(c -> c.getId() == id).findFirst();

        if(idEncontrado.isPresent()){
            contatos.remove(idEncontrado.get());
            System.out.println("Contato removido com sucesso!");
            return;
        }

        throw new ContatoNaoExisteException( "contato inexistente.");
    }



}
