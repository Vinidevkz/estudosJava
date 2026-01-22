package execucao;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Listas {

	public static void main(String[] args) {
		
		//Uma lista onde cada elemento será uma classe de um tipo primitivo (wrapper class)
		List<String> nomes = new ArrayList<>();
		List<Integer> idades = new ArrayList<>();
		List<Boolean> status = new ArrayList<>();
		
		nomes.add("Vinicius"); //posição 0
		nomes.add("Jorge"); //posição 1
		nomes.add("Araujo"); //posição 2
		nomes.add(1, "Sabrina"); //empurra o "Jorge" que está na posição 1 para a 2 e coloca 
		//a "Sabrina" no lugar dele.
		
		System.out.println(nomes); // -> [Vinicius, Sabrina, Jorge]
		
		System.out.println("------------------");
		
		// for each para mostrar em sequência:
		for(String x : nomes) {
			System.out.println(x);
		}
		
		System.out.println("------------------");
		
		//método remove e removeIf:
		
		//nomes.remove(0); //remove o indice 0 da lista
		nomes.removeIf(x -> x.charAt(0) == 'S');
		
		System.out.println(nomes);
		
		//gerando uma nova lista e filtrando dados:
		
		System.out.println("------------------");
		
		List<String> nomesComA = nomes.stream().filter(x -> x.charAt(0) == 'A').collect(Collectors.toList());
		
		System.out.println(nomesComA);
		
		//pegando o primeiro elemento da lista que atenda pelo filtro:
		
		System.out.println("------------------");
		
		String primeiroNome = nomes.stream().filter(x -> x.charAt(0) == 'J').findFirst().orElse(null);
		
		System.out.println(primeiroNome);
		
	}

}
