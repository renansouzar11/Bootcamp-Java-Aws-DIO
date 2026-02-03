package dio1;

public abstract class User {
	
	private String name;
    private String email;
    private String password;
    private boolean administrador;
    private boolean logado;
    
	public User(String name, String email, String password, boolean administrador) {
		this.name = name;
		this.email = email;
		this.password = password;
		this.administrador = administrador;
		this.logado = false;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isAdministrador() {
		return administrador;
	}

	public void setAdministrador(boolean administrador) {
		this.administrador = administrador;
	}

	public boolean isLogado() {
		return logado;
	}

	public void setLogado(boolean logado) {
		this.logado = logado;
	}
	
	public void logIn(String password) {
		if (this.password.equals(password)) {
			logado = true;
			System.out.println("VOCÊ ESTÁ LOGADO");
		} else {
			System.out.println("INCORRETO");
		}
	}
	
	public void logOff() {
		logado = false;
		System.out.println(name + "realizou logoff.");
	}
    
	public void alterarSenha(String atualPassword, String newPassword) {
        if (this.password.equals(atualPassword)) {
            this.password = newPassword;
            System.out.println("Senha alterada com sucesso.");
        } else {
            System.out.println("Senha atual incorreta.");
        }
    }
	
	public void alterarDados(String newName, String newEmail) {
        this.name = newName;
        this.email = newEmail;
        System.out.println("Dados alterados com sucesso.");
    }
}
