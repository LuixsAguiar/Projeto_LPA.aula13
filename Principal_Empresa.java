package projeto_LPA.aula13;

public class Principal_Empresa {
	public static void main(String[] args) {
		
		Departamento departamento = new Departamento("Recursos Humanos");
		Empresa empresa = new Empresa("FiberCastel", departamento);

		System.out.println("A empresa: " + empresa.getNome() + " pertence ao departamento: "
				+ empresa.getDepartamento().getNome());
	}
}