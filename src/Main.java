
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author ritag
 */
public class Main {

    /**
     * @param args the command line arguments
     * @throws java.lang.Exception
     */
    public static void main(String[] args) throws Exception {
        
        ArrayList<Utilizador> users = new ArrayList<>();
        ArrayList<Veiculo> veiculos = new ArrayList<>();
        ArrayList<Reserva> reservas = new ArrayList<>();
        ArrayList<Venda> vendas = new ArrayList<>();

        //Add new admin
        Utilizador admin = new Utilizador("admin", "admin", "admin",TipoUtilizador.ADMIN);
        registerUser(users, admin);
        Veiculo v1 = new Veiculo(1, "Audi", "a5", "2019", "17900", EstadoVeiculo.ATIVO);
        registerVeiculo(veiculos, v1);        
        Reserva r1 = new Reserva(1, admin, v1, new Date());
        registerReserva(reservas, r1);
        Venda v2 = new Venda(1, admin, new Date());
        registerVenda(vendas, v2);
        
        
        //Create files
        File file = new File("users.dat");
        File file1 = new File("veiculos.dat");
        File file2 = new File("reservas.dat");
        File file3 = new File("vendas.dat");
        
        //Create new file users.dat if it doesn't exits
        if (!file.exists()) {
            try {
                file.createNewFile();
                FileOutputStream fos = new FileOutputStream("users.dat");
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(users);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        
        // Create veiculos.dat file if it doesn't exist
        if (!file1.exists()) {
            try {
                file1.createNewFile();
                FileOutputStream fos = new FileOutputStream("veiculos.dat");
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(veiculos);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        // Create reservas.dat file if it doesn't exist
        if (!file2.exists()) {
            try {
                file2.createNewFile();
                FileOutputStream fos = new FileOutputStream("reservas.dat");
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(reservas);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        // Create vendas.dat file if it doesn't exist
        if (!file3.exists()) {
            try {
                file3.createNewFile();
                FileOutputStream fos = new FileOutputStream("vendas.dat");
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(vendas);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        
        //Load users
        users = carregarUsers();
        veiculos = carregarVeiculos();
        reservas = carregarReservas();
        vendas = carregarVenda();
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("-----------------------------------");
        System.out.println("|               MENU              |");
        System.out.println("|      1- Registar nova conta     |");
        System.out.println("|      2- Iniciar Sessao          |");
        System.out.println("|      3 - Sair                   |");
        System.out.println("-----------------------------------");
        System.out.println("Escolha uma opcao: ");


        /*for (Utilizador user : users) {
            System.out.println(user.getUsername());
            System.out.println(user.getPassword());

        }*/
        int opcao  = scanner.nextInt();
        scanner.nextLine();

        switch (opcao){    
            case 1:
                System.out.println("Nome: ");
                String name = scanner.nextLine().trim();
                System.out.println("Username: ");
                String username = scanner.nextLine().trim();
                System.out.println("Password: ");
                String password = scanner.nextLine().trim();
                System.out.println("Insira o tipo de utilizador: (ADMIN, USER_MANAGER, USER) ");
                String tipoString = scanner.nextLine().trim();

                TipoUtilizador tipo = null;
                // Check if the user type string is empty
                if (tipoString.isEmpty()) {
                    System.out.println("Tipo de utilizador nao introduzido!");
                    break;
                }
                try {
                    tipo = TipoUtilizador.valueOf(tipoString);
                } catch (IllegalArgumentException ex) {
                    System.out.println("Tipo de utilizador invalido!");
                    break;
                }

                // Create the new user object
                Utilizador user = new Utilizador(username, password, name, tipo);
                // Add the new user to the list of users
                registerUser(users, user);
                //users.add(user);
                break;
                    
                
            case 2:
                Utilizador user1 = null;
                do {
                    System.out.print("Username: ");
                    String uname = scanner.nextLine();
                    System.out.print("Password: ");
                    String pw = scanner.nextLine();
                    
                    // Try to log in the user
                    user1 = login(uname, pw, users);
                    
                    } while (user1 == null);
                    // Check the user type and show the appropriate menu
                    if (user1.getTipo() == TipoUtilizador.ADMIN) {
                        System.out.println("Ola " + user1.getNome() + "!");
                        adminMenu(users, veiculos, reservas, vendas);
                    } else if (user1.getTipo() == TipoUtilizador.USER) {
                        System.out.println("Ola " + user1.getNome() + "!");
                        userMenu(users, veiculos, reservas, vendas);
                    } else if (user1.getTipo() == TipoUtilizador.USER_MANAGER) {
                        System.out.println("Ola " + user1.getNome() + "!");
                        managerMenu(users, veiculos, reservas, vendas);
                    }
                    break;
            case 3: 
                break;
        }
        scanner.close();

    }    
    
    //MENU ADMIN
    public static void adminMenu(ArrayList<Utilizador> users, ArrayList<Veiculo> veiculos, ArrayList<Reserva> reservas, ArrayList<Venda> vendas) throws Exception {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("-----------------------------------");
        System.out.println("|            ADMIN MENU           |");
        System.out.println("|---------------------------------|");       
        System.out.println("|      1 - Adicionar Veiculos     |");
        System.out.println("|      2 - Listar Veiculos        |");
        System.out.println("|      3 - Listar Reservas        |");
        System.out.println("|      4 - Validar Reservas       |");
        System.out.println("|      5 - Listar Vendas          |");
        System.out.println("|      6 - Listar Utilizadores    |");
        System.out.println("|      7 - Sair                   |");
        System.out.println("-----------------------------------");
        System.out.println("Escolha uma opcao: ");

        int opcao  = sc.nextInt();
        sc.nextLine();

        switch (opcao){
            case 1: 
                System.out.println("Insira o ID: ");
                int id = sc.nextInt();
                System.out.println("Insira a Marca: ");
                String marca = sc.next();
                System.out.println("Insira o Modelo: ");
                String modelo = sc.next();
                System.out.println("Insira o Ano: ");
                String ano = sc.next();
                System.out.println("Insira o Preco: ");
                String preco = sc.next();
                System.out.println("Insira o Estado (ATIVO, INATIVO): ");
                String estadoString = sc.next().trim();

                EstadoVeiculo estado = null;
                // Check if the user type string is empty
                if (estadoString.isEmpty()) {
                    System.out.println("Estado do veiculo nao introduzido!");
                    break;
                }
                try {
                    estado = EstadoVeiculo.valueOf(estadoString);
                } catch (IllegalArgumentException ex) {
                    System.out.println("Estado do veiculo invalido!");
                    break;
                }
                // Create the new user object
                Veiculo veiculo = new Veiculo(id, marca, modelo, ano, preco, estado);
                // Add the new user to the list of users
                registerVeiculo(veiculos, veiculo);
                System.out.println("Adicionado!");
                //users.add(user);
                break;

            case 2 : 
                listarVeiculos(veiculos);
                System.out.println("-----------------------------------");
                sc = new Scanner(System.in);
                System.out.println("-----------------------------------");
                System.out.println("|             VEICULOS            |");
                System.out.println("|---------------------------------|");
                System.out.println("|      1 - Desativar Veiculo      |");
                System.out.println("|      2 - Editar veiculo         |"); //falta
                System.out.println("|      3 - Eliminar veiculo       |"); //falta
                System.out.println("|      4 - Sair                   |");
                System.out.println("-----------------------------------");
                System.out.println("Escolha uma opcao: ");

                int opc  = sc.nextInt();
                sc.nextLine();
                
                switch(opc){
                    case 1:
                        desativarVeiculo(veiculos);
                        carregarVeiculos();
                        break;   
                    case 2:
                        editarVeiculo(veiculos);
                        break;
                    case 3:
                        deleteVeiculo(veiculos);
                        break;
                    case 4:
                        return;
                }               
            case 3:
                listarReservas(reservas);
                break;
            case 4:
                validarRerserva(reservas);
                break;
            case 5:
                listarVendas(vendas);
                break;
            case 6: 
                listarUtilizadores(users);
                System.out.println("-----------------------------------");
                sc = new Scanner(System.in);
                System.out.println("-----------------------------------");
                System.out.println("|           UTILIZADORES          |");
                System.out.println("|---------------------------------|");
                System.out.println("|      1 - Editar utilizador      |"); 
                System.out.println("|      2 - Eliminar utilizador    |"); 
                System.out.println("|      3 - Sair                   |");
                System.out.println("-----------------------------------");
                System.out.println("Escolha uma opcao: ");

                int opc1  = sc.nextInt();
                sc.nextLine();
                
                switch(opc1){
                    case 1:
                        editarUtilizadores(users);
                        break;
                    case 2:
                        deleteUtilizador(users);
                        break;
                    case 3:
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;    
                } 
            case 7:  
                break;
        }        
        sc.close();       
    }
    
    
    //MENU USER
    public static void userMenu(ArrayList<Utilizador> users, ArrayList<Veiculo> veiculos, ArrayList<Reserva> reservas, ArrayList<Venda> vendas) throws Exception{
        
        Scanner sc = new Scanner(System.in);
        System.out.println("---------------------------------------");
        System.out.println("|              USER MENU              |");
        System.out.println("|--------------------------------------");
        System.out.println("|         1 - Listar Veiculos         |");
        System.out.println("|         2 - Reservar Veiculo        |");
        System.out.println("|         3 - Comprar Veiculo         |");
        System.out.println("|         4 - Sair                    |");
        System.out.println("---------------------------------------");
        System.out.println("Escolha uma opcao: ");

        int opcao  = sc.nextInt();
        sc.nextLine();

        switch (opcao){
            case 1 : //listar
                listarVeiculosAtivos(veiculos);
                break;
            
            case 2: //reservar
                Reservar(reservas, veiculos, users);       
                break;
                
            case 3:  //comprar
                venda(vendas, reservas, users);
                break; 
                
            case 4:
                sc.close();
        }
        
    }
    
    //MENU MANAGER
    public static void managerMenu(ArrayList<Utilizador> users, ArrayList<Veiculo> veiculos, ArrayList<Reserva> reservas, ArrayList<Venda> vendas) throws Exception{
        Scanner sc = new Scanner(System.in);
        System.out.println("---------------------------------------");
        System.out.println("|             MANAGER MENU            |");
        System.out.println("|-------------------------------------|");
        System.out.println("|        1 - Adicionar Veiculos       |");
        System.out.println("|        2 - Listar Veiculos          |");
        System.out.println("|        3 - Listar Reservas          |");
        System.out.println("|        4 - Validar Reservas         |");
        System.out.println("|        5 - Listar Vendas            |");
        System.out.println("|        6 - Listar Utilizadores      |");
        System.out.println("|        7 - Sair                     |");
        System.out.println("---------------------------------------");
        System.out.println("Escolha uma opcao: ");

        int opcao  = sc.nextInt();
        sc.nextLine();

        switch (opcao){
            case 1: 
                System.out.println("Insira o ID: ");
                int id = sc.nextInt();
                System.out.println("Insira a Marca: ");
                String marca = sc.next();
                System.out.println("Insira o Modelo: ");
                String modelo = sc.next();
                System.out.println("Insira o Ano: ");
                String ano = sc.next();
                System.out.println("Insira o Preco: ");
                String preco = sc.next();
                System.out.println("Insira o Estado (ATIVO, INATIVO): ");
                String estadoString = sc.next().trim();

                EstadoVeiculo estado = null;
                // Check if the user type string is empty
                if (estadoString.isEmpty()) {
                    System.out.println("Estado do veiculo nao introduzido!");
                    break;
                }
                try {
                    estado = EstadoVeiculo.valueOf(estadoString);
                } catch (IllegalArgumentException ex) {
                    System.out.println("Estado do veiculo invalido");
                    break;
                }
                // Create the new user object
                Veiculo veiculo = new Veiculo(id, marca, modelo, ano, preco, estado);
                // Add the new user to the list of users
                registerVeiculo(veiculos, veiculo);
                System.out.println("Adicionado!");
                //users.add(user);
                break;

            case 2 : 
                listarVeiculos(veiculos);
                System.out.println("-----------------------------------");
                sc = new Scanner(System.in);
                System.out.println("-----------------------------------");
                System.out.println("|             VEICULOS            |");
                System.out.println("|---------------------------------|");
                System.out.println("|      1 - Desativar Veiculo      |"); 
                System.out.println("|      2 - Sair                   |");
                System.out.println("-----------------------------------");
                System.out.println("Escolha uma opcao: ");

                int opc  = sc.nextInt();
                sc.nextLine();
                
                switch(opc){
                    case 1:
                        desativarVeiculo(veiculos);
                        carregarVeiculos();
                    break;  
                    case 2:
                        return;
                }
            case 3:
                listarReservas(reservas);
                break;
            case 4:
                validarRerserva(reservas);
                break;
            case 5:
                listarVendas(vendas);
                break;
            case 6:
                listarUtilizadores(users);
                break;
            case 7:                 
                break;               
        }
        sc.close();
    }
    
    //LOGIN
    public static Utilizador login(String username, String password, ArrayList<Utilizador> users) {
        for (Utilizador user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                System.out.println("Login efetuado com sucesso");
                return user;
            }
        }
        System.out.println("Username ou password invalidas!");
        return null;
    }

    //REGISTER + LOAD METHODS    
    public static ArrayList<Utilizador> registerUser(ArrayList<Utilizador> users, Utilizador newUser) {
        // Check if the list of users is empty
        if (users.isEmpty()) {
            users.add(newUser);
            return users;
        }

        // Check if the new user's username is already in use
        for (Utilizador user : users) {
            if (user.getUsername().equals(newUser.getUsername())) {
                System.out.println("Username ja esta em uso, escolha outro.");
                return users;
            }
        }
        // Add the new user to the list of users
        users.add(newUser);

        // serialize the users list and save it to a file
        try (FileOutputStream fos = new FileOutputStream("users.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(users);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    public static ArrayList<Utilizador> carregarUsers() throws Exception {
        FileInputStream fileIn = new FileInputStream("users.dat");
        ObjectInputStream in = new ObjectInputStream(fileIn);
        ArrayList<Utilizador> users = (ArrayList<Utilizador>) in.readObject();
        in.close();
        fileIn.close();
        return users;
    }
    
    //VEICULOS  
    public static ArrayList<Veiculo> registerVeiculo(ArrayList<Veiculo> veiculos, Veiculo newVeiculo) {
        // Check if the list of users is empty
        if (veiculos.isEmpty()) {
            veiculos.add(newVeiculo);
            return veiculos;
        }

        // Check if the new user's username is already in use
        for (Veiculo veiculo : veiculos) {
            if(veiculo.getId() == newVeiculo.getId()){
                System.out.println("Veiculo com o id inserido ja existe");
                return veiculos;
            }
        }

        // Add the new user to the list of users
        veiculos.add(newVeiculo);

        // serialize the users list and save it to a file
        try (FileOutputStream fos = new FileOutputStream("veiculos.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(veiculos);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return veiculos;
    }

    public static ArrayList<Veiculo> carregarVeiculos() throws Exception {
        FileInputStream fileIn = new FileInputStream("veiculos.dat");
        ObjectInputStream in = new ObjectInputStream(fileIn);
        ArrayList<Veiculo> veiculos = (ArrayList<Veiculo>) in.readObject();
        in.close();
        fileIn.close();
        return veiculos;
    }
    
    //RESERVAS
    public static ArrayList<Reserva> registerReserva(ArrayList<Reserva> reservas, Reserva newReserva) {
        // Check if the list of users is empty
        if (reservas.isEmpty()) {
            reservas.add(newReserva);
            return reservas;
        }
        // Check if the new user's username is already in use
        for (Reserva reserva : reservas) {
            if (reserva.getId() == newReserva.getId()) {
                System.out.println("Reserva ja existe no sistema!");
                return reservas;
            }
        }
        // Add the new user to the list of users
        reservas.add(newReserva);

        // serialize the users list and save it to a file
        try (FileOutputStream fos = new FileOutputStream("reservas.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(reservas);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return reservas;
    }

    public static ArrayList<Reserva> carregarReservas() throws Exception {
        FileInputStream fileIn = new FileInputStream("reservas.dat");
        ObjectInputStream in = new ObjectInputStream(fileIn);
        ArrayList<Reserva> reservas = (ArrayList<Reserva>) in.readObject();
        in.close();
        fileIn.close();
        return reservas;
    }
    
    //VENDAS
    public static ArrayList<Venda> registerVenda(ArrayList<Venda> vendas, Venda newVenda) {
        // Check if the list of users is empty
        if (vendas.isEmpty()) {
            vendas.add(newVenda);
            return vendas;
        }
        // Check if the new user's username is already in use
        for (Venda venda : vendas) {
            if (venda.getId() == newVenda.getId()) {
                System.out.println("Venda ja existe no sistema!");
                return vendas;
            }
        }
        // Add the new user to the list of users
        vendas.add(newVenda);

        // serialize the users list and save it to a file
        try (FileOutputStream fos = new FileOutputStream("vendas.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(vendas);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return vendas;
    }
    
    public static ArrayList<Venda> carregarVenda() throws Exception {
        FileInputStream fileIn = new FileInputStream("vendas.dat");
        ObjectInputStream in = new ObjectInputStream(fileIn);
        ArrayList<Venda> vendas = (ArrayList<Venda>) in.readObject();
        in.close();
        fileIn.close();
        return vendas;
    }    
    
    
    //LISTAGENS:
    public static void listarUtilizadores(ArrayList<Utilizador> users){
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira o tipo de utilizador (ADMIN, USER_MANAGER, USER) ");
        String tipoString = sc.nextLine().trim();
        TipoUtilizador tipo = null;
        // Check if the user type string is empty
        if (tipoString.isEmpty()) {
            System.out.println("Tipo de utilizador nao inserido!");
            return;
        }
        try {
            tipo = TipoUtilizador.valueOf(tipoString);
        } catch (IllegalArgumentException ex) {
            System.out.println("Tipo de utilizador invalido!");
            return;
        }

        for(Utilizador user : users){
            if (user.getTipo().equals(tipo)) {
                if(user.getTipo() == TipoUtilizador.ADMIN){
                    System.out.println("Administrador | Nome: " + user.getNome() + " | Username: " + user.getUsername() + " | Password: " + user.getPassword() + " ");
                }
                else if(user.getTipo() == TipoUtilizador.USER){
                    System.out.println("User | Nome: " + user.getNome() + " | Username: " + user.getUsername() + " | Password: " + user.getPassword() + " ");
                }
                else if(user.getTipo() == TipoUtilizador.USER_MANAGER){
                    System.out.println("Manager | Nome: " + user.getNome() + " | Username: " + user.getUsername() + " | Password: " + user.getPassword() + " ");
                }
            }
        }
    }
    
    public static void listarVeiculosAtivos(ArrayList<Veiculo> veiculos){
        for(Veiculo veiculo : veiculos){
            if(veiculo.getEstado().equals(EstadoVeiculo.ATIVO)){
                System.out.println("Veiculos Ativos:");
                System.out.println("ID: " + veiculo.getId() + " | Marca: " + veiculo.getMarca() + " | Modelo: " + veiculo.getModelo() + " | Ano: " + veiculo.getAno() + " | Estado: " + veiculo.getEstado() + " ");
            }            
        }    
    }
    
    public static void listarVeiculos(ArrayList<Veiculo> veiculos){
        for(Veiculo veiculo : veiculos){
            System.out.println("Veiculos:");
            System.out.println("ID: " + veiculo.getId() + " | Marca: " + veiculo.getMarca() + " | Modelo: " + veiculo.getModelo() + " | Ano: " + veiculo.getAno() + " | Preco: " + veiculo.getPreco() + " | Estado: " + veiculo.getEstado() + " ");            
        }    
    }
    
    public static void listarVendas(ArrayList<Venda> vendas){
        for(Venda venda : vendas){
            System.out.println("Vendas:");
            System.out.println("ID: " + venda.getId() + " | Utilizador: " + venda.getUser() + " | Data de Reserva: " + venda.getData() + " ");            
        }    
    }
    
    public static void listarReservas(ArrayList<Reserva> reservas){
        for(Reserva reserva : reservas){
            System.out.println("Reservas:");
            System.out.println("ID: " + reserva.getId() + " | Utilizador: " + reserva.getUtilizador() + " | Veiculo: " + reserva.getVeiculo() + " | Data de Reserva: " + reserva.getData() + " ");            
        }    
    } 
    
    //DESATIVAR VEICULO
    public static void desativarVeiculo(ArrayList<Veiculo> veiculos) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira id do veiculo: ");
        int id = sc.nextInt();
        sc.nextLine();
        Veiculo selectedCar = getCarById(id, veiculos);
        if(selectedCar == null){
            System.out.println("Id invalido!");
            return;
        }
        selectedCar.setEstado(EstadoVeiculo.INATIVO);
        System.out.println("Veículo desativado com sucesso!");
        try (FileOutputStream fos = new FileOutputStream("veiculos.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(veiculos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    //Reservar
    public static void Reservar(ArrayList<Reserva> reservas, ArrayList<Veiculo> veiculos, ArrayList<Utilizador> users) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        listarVeiculosAtivos(veiculos);
        System.out.println("Insira o ID do veiculo a reservar: ");
        int id = sc.nextInt();
        System.out.println("Insira o seu username");
        String username = sc.next();
        System.out.println("Insira o ID da sua reserva: ");
        int idR = sc.nextInt();
        
        
        Veiculo selectedCar = getCarById(id, veiculos);
        if(selectedCar == null){
            System.out.println("Id invalido!");
            return;
        }
        if(selectedCar.getEstado().equals(EstadoVeiculo.INATIVO)){
            System.out.println("Veiculo nao disponivel");
            return;
        }
        Utilizador selectedUser = getUserByUsername(username, users);
        if(selectedUser == null){
            System.out.println("Username invalido!");
            return;
        }
        Reserva newReserva = new Reserva(idR, selectedUser, selectedCar, new Date());
        registerReserva(reservas, newReserva);    
        desativarVeiculo(veiculos);
        System.out.println("Reserva efetuada!");
        return;
    }

    public static Veiculo getCarById(int id, ArrayList<Veiculo> veiculos) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getId() == id) {
                return veiculo;
            }
        }
        return null;
    }
    
    public static Utilizador getUserByUsername(String username, ArrayList<Utilizador> users) {
        for (Utilizador user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }
    
    public static Reserva getReservaById(int id, ArrayList<Reserva> reservas) {
        for (Reserva reserva : reservas) {
            if (reserva.getId() == id) {
                return reserva;
            }
        }
        return null;
    }
    
    //VALIDAR RESERVA
    public static void validarRerserva(ArrayList<Reserva> reservas){
        Scanner sc = new Scanner(System.in);
            
        System.out.println("Reservas:");
        listarReservas(reservas);
        System.out.println("Insira o ID da reserva que pretende validar: ");
        int id = sc.nextInt();
        
        for(Reserva reserva : reservas){
            if(reserva.getId() == id){
                reserva.setIsValida(true);
            }
        }
        try (FileOutputStream fos = new FileOutputStream("reservas.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(reservas);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void listarReservasValidas(ArrayList<Reserva> reservas){
        for(Reserva reserva : reservas){
            if(reserva.isValida == true){
                System.out.println("ID: " + reserva.getId() + " | Utilizador: " + reserva.getUtilizador() + " | Veiculo: " + reserva.getVeiculo() + " | Data de Reserva: " + reserva.getData() + " | Is Valida? " + reserva.isIsValida() + " ");
            }
        }
    }
    
    public static void removerReservaVendida(ArrayList<Reserva> reservas, ArrayList<Venda> vendas){
        for(Venda venda : vendas){
            for(Reserva reserva : reservas){
                if(venda.isConcluida == true){
                    vendas.remove(reserva);
                }
            }            
        }
    }
    
    public static void venda(ArrayList<Venda> vendas, ArrayList<Reserva> reservas, ArrayList<Utilizador> users){
        Scanner sc = new Scanner(System.in);
        System.out.println("Reservas validas: ");
        listarReservasValidas(reservas);            
        
        System.out.println("Insira o seu usernam: ");
        String username = sc.next();
        System.out.println("Insira o id da reserva: ");
        int id = sc.nextInt();
        System.out.println("Insira o id da compra: ");
        int idC = sc.nextInt();
        
        
        Utilizador selectedUser = getUserByUsername(username, users);
        if(selectedUser == null){
            System.out.println("Username invalido!");
            return;
        }
        
        for(Venda venda : vendas){
            if(venda.getId() == idC){
                venda.isConcluida = true;
            }
        }
        
        Venda newVenda = new Venda(idC, selectedUser, new Date());
        registerVenda(vendas, newVenda);
        removerReservaVendida(reservas, vendas);
        System.out.println("Venda concluida!");
    }
    
    public static void editarUtilizadores(ArrayList<Utilizador> users) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o username do utilizador");
        String oldUsername = scanner.nextLine();
        Utilizador userToEdit = null;
        for (Utilizador user : users) {
            if (user.getUsername().equals(oldUsername)) {
                userToEdit = user;
                break;
            }
        }

        if (userToEdit == null) {
            System.out.println("Utilizador não encontrado.");
        } else {
            System.out.println("Nome: ");
            String name = scanner.nextLine().trim();
            System.out.println("Username: ");
            String newUsername = scanner.nextLine().trim();
            // check if there is another user with the same new username
            for (Utilizador user : users) {
                if (user.getUsername().equals(newUsername) && !user.getUsername().equals(oldUsername)) {
                    System.out.println("Username ja usado, " + newUsername + ". Por favor escolha outro username");
                    return;
                }
            }
            System.out.println("Password: ");
            String nPassword = scanner.nextLine().trim();
            System.out.println("Insira o tipo de utilizador (ADMIN, USER_MANAGER, USER) ");
            String tipoString = scanner.nextLine().trim();

            TipoUtilizador tipo = null;
            // Check if the user type string is empty
            if (tipoString.isEmpty()) {
                System.out.println("Tipo de utilizador nao introduzido!");
                return;
            }
            try {
                tipo = TipoUtilizador.valueOf(tipoString);
            } catch (IllegalArgumentException ex) {
                System.out.println("Tipo de utilizador invalido!");
                return;
            }
            userToEdit.setNome(name);
            userToEdit.setUsername(newUsername);
            userToEdit.setPassword(nPassword);
            userToEdit.setTipo(tipo);
            try (FileOutputStream fos = new FileOutputStream("users.dat");
                 ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                oos.writeObject(users);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }
    
    public static void deleteUtilizador(ArrayList<Utilizador> users) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o username: ");
        String username = scanner.nextLine();
        Utilizador userToDelete = null;
        for (Utilizador user : users) {
            if (user.getUsername().equals(username)) {
                userToDelete = user;
                break;
            }
        }

        if (userToDelete == null) {
            System.out.println("Utilizador não encontrado.");
        } else {
            users.remove(userToDelete);
            try (FileOutputStream fos = new FileOutputStream("users.dat");
                 ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                oos.writeObject(users);
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Utilizador " + username + " foi eliminado com sucesso.");
        }
    }
    
    public static void editarVeiculo(ArrayList<Veiculo> veiculos) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o ID do veículo:");
        int id = scanner.nextInt();
        Veiculo veiculoToEdit = null;
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getId() == id) {
                veiculoToEdit = veiculo;
                break;
            }
        }

        if (veiculoToEdit == null) {
            System.out.println("Veículo não encontrado.");
        } else {
            System.out.println("Marca:");
            String marca = scanner.next().trim();
            System.out.println("Modelo:");
            String modelo = scanner.next().trim();
            System.out.println("Ano:");
            String ano = scanner.next().trim();
            System.out.println("Preço:");
            String preco = scanner.next().trim();
            System.out.println("Estado do veículo (ATIVO/INATIVO):");
            String estadoString = scanner.next().trim();

            EstadoVeiculo estado = null;
            if (estadoString.isEmpty()) {
                System.out.println("Estado do veiculo nao introduzido.");
                return;
            }
            try {
                estado = EstadoVeiculo.valueOf(estadoString);
            } catch (IllegalArgumentException ex) {
                System.out.println("Estado invalido!");
                return;
            }

            veiculoToEdit.setMarca(marca);
            veiculoToEdit.setModelo(modelo);
            veiculoToEdit.setAno(ano);
            veiculoToEdit.setPreco(preco);
            veiculoToEdit.setEstado(estado);
            try (FileOutputStream fos = new FileOutputStream("veiculos.dat");
                 ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                oos.writeObject(veiculos);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void deleteVeiculo(ArrayList<Veiculo> veiculos) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o ID do veículo:");
        int id = scanner.nextInt();
        Veiculo veiculoToDelete = null;
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getId() == id) {
                veiculoToDelete = veiculo;
                break;
            }
        }

        if (veiculoToDelete == null) {
            System.out.println("Veículo nao encontrado.");
        } else {
            veiculos.remove(veiculoToDelete);
            try (FileOutputStream fos = new FileOutputStream("veiculos.dat");
                 ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                oos.writeObject(veiculos);
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Veículo " + id + " foi eliminado com sucesso.");
        }
    }
    
    
}