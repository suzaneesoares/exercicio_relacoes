package exercicios_relacoes;

public class PrincipalEmpresa {

	public static void main(String[] args) {
		Departamento departamento = new Departamento("Marketing");
		Empresa empresa= new Empresa("X", departamento);

		System.out.println("A empresa é: " + empresa.getNome() + "\nDepartamento é: " + departamento.getNome());
	}

}
