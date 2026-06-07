package javacoworking01;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ==========================================
// 1. ABSTRACCIÓN: CLASE BASE ABSTRACTA
// ==========================================
abstract class EntidadBase {
    private int id;
    private String estado;

    public EntidadBase(int id, String estado) {
        this.id = id;
        this.estado = estado;
    }

    // Encapsulamiento: Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    // Métodos abstractos que representarán el CRUD
    public abstract void registrar();
    public abstract void modificar(EntidadBase entidad);
}

// ==========================================
// 2. CLASE USUARIOS (HERENCIA)
// ==========================================
class Usuario extends EntidadBase {
    private String nombre;
    private String email;
    private String password;

    public Usuario(int id, String nombre, String email, String password, String estado) {
        super(id, estado);
        this.nombre = nombre;
        this.email = email;
        this.password = password;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public void registrar() {
        System.out.println("-> Usuario [" + nombre + "] registrado exitosamente.");
    }

    @Override
    public void modificar(EntidadBase entidad) {
        if (entidad instanceof Usuario) {
            Usuario u = (Usuario) entidad;
            this.nombre = u.getNombre();
            this.email = u.getEmail();
            this.password = u.getPassword();
            this.setEstado(u.getEstado());
            System.out.println("-> Usuario ID " + getId() + " modificado exitosamente.");
        }
    }

    @Override
    public String toString() {
        return "ID: " + getId() + " | Nombre: " + nombre + " | Email: " + email + " | Estado: " + getEstado();
    }
}

// ==========================================
// 3. CLASE ESTACIONES DE TRABAJO
// ==========================================
class EstacionTrabajo extends EntidadBase {
    private String nombre;
    private String ubicacion;

    public EstacionTrabajo(int id, String nombre, String ubicacion, String estado) {
        super(id, estado);
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    @Override
    public void registrar() {
        System.out.println("-> Estacion [" + nombre + "] registrada exitosamente.");
    }

    @Override
    public void modificar(EntidadBase entidad) {
        if (entidad instanceof EstacionTrabajo) {
            EstacionTrabajo e = (EstacionTrabajo) entidad;
            this.nombre = e.getNombre();
            this.ubicacion = e.getUbicacion();
            this.setEstado(e.getEstado());
            System.out.println("-> Estacion ID " + getId() + " modificada exitosamente.");
        }
    }

    @Override
    public String toString() {
        return "ID: " + getId() + " | Estacion: " + nombre + " | Ubicacion: " + ubicacion + " | Estado: " + getEstado();
    }
}

// ==========================================
// 4. CLASE RESERVAS
// ==========================================
class Reserva extends EntidadBase {
    private int idUsuario;
    private int idEstacion;
    private String fechaReserva; 
    private String horaInicio;
    private String horaFin;

    public Reserva(int id, int idUsuario, int idEstacion, String fechaReserva, String horaInicio, String horaFin, String estado) {
        super(id, estado);
        this.idUsuario = idUsuario;
        this.idEstacion = idEstacion;
        this.fechaReserva = fechaReserva;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public int getIdUsuario() { return idUsuario; }
    public int getIdEstacion() { return idEstacion; }
    public String getFechaReserva() { return fechaReserva; }
    public String getHoraInicio() { return horaInicio; }
    public String getHoraFin() { return horaFin; }

    public void setFechaReserva(String fechaReserva) { this.fechaReserva = fechaReserva; }
    public void setHoraInicio(String horaInicio) { this.horaInicio = horaInicio; }
    public void setHoraFin(String horaFin) { this.horaFin = horaFin; }

    @Override
    public void registrar() {
        System.out.println("-> Reserva ID " + getId() + " registrada con exito.");
    }

    @Override
    public void modificar(EntidadBase entidad) {
        if (entidad instanceof Reserva) {
            Reserva r = (Reserva) entidad;
            this.fechaReserva = r.getFechaReserva();
            this.horaInicio = r.getHoraInicio();
            this.horaFin = r.getHoraFin();
            this.setEstado(r.getEstado());
            System.out.println("-> Reserva ID " + getId() + " modificada exitosamente.");
        }
    }

    @Override
    public String toString() {
        return "ID Reserva: " + getId() + " | Usuario: " + idUsuario + " | Estacion: " + idEstacion + 
               " | Fecha: " + fechaReserva + " | Horario: " + horaInicio + " a " + horaFin + " | Estado: " + getEstado();
    }
}

// ==========================================
// 5. CLASE ORDENES DE RESERVA
// ==========================================
class OrdenReserva extends EntidadBase {
    private int idReserva;
    private String fechaEmision;

    public OrdenReserva(int id, int idReserva, String fechaEmision, String estado) {
        super(id, estado);
        this.idReserva = idReserva;
        this.fechaEmision = fechaEmision;
    }

    public int getIdReserva() { return idReserva; }
    public String getFechaEmision() { return fechaEmision; }
    
    @Override
    public void registrar() {
        System.out.println("-> Orden de Reserva ID " + getId() + " emitida.");
    }

    @Override
    public void modificar(EntidadBase entidad) {
        if (entidad instanceof OrdenReserva) {
            OrdenReserva o = (OrdenReserva) entidad;
            this.setEstado(o.getEstado());
            System.out.println("-> Orden ID " + getId() + " modificada exitosamente.");
        }
    }

    @Override
    public String toString() {
        return "ID Orden: " + getId() + " | ID Reserva: " + idReserva + " | Emitida: " + fechaEmision + " | Estado: " + getEstado();
    }
}

// ==========================================
// SERVICIO DE GESTIÓN
// ==========================================
class CoworkingSistema {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();
    private List<EstacionTrabajo> estaciones = new ArrayList<>();
    private List<OrdenReserva> ordenes = new ArrayList<>();

    private <T extends EntidadBase> void ordenarLista(List<T> lista) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (lista.get(j).getId() > lista.get(j + 1).getId()) {
                    T temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
    }

    private <T extends EntidadBase> int busquedaBinaria(List<T> lista, int idBuscado) {
        ordenarLista(lista); 
        int izq = 0, der = lista.size() - 1;
        while (izq <= der) {
            int medio = izq + (der - izq) / 2;
            if (lista.get(medio).getId() == idBuscado) {
                return medio; 
            }
            if (lista.get(medio).getId() < idBuscado) {
                izq = medio + 1;
            } else {
                der = medio - 1;
            }
        }
        return -1; 
    }

    // --- CRUDOPERACIONES ---
    public void crudUsuarios(Scanner sc) {
        System.out.println("\n--- USUARIOS ---");
        System.out.println("1. Registrar | 2. Consultar | 3. Modificar | 4. Listar | 5. Baja (Inactivar)");
        System.out.print("Seleccione opcion: ");
        int op = sc.nextInt(); sc.nextLine();

        if (op == 1) {
            System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
            if(busquedaBinaria(usuarios, id) != -1) { System.out.println("Error: ID ya existe."); return; }
            System.out.print("Nombre: "); String nom = sc.nextLine();
            System.out.print("Email: "); String email = sc.nextLine();
            System.out.print("Password: "); String pass = sc.nextLine();
            Usuario u = new Usuario(id, nom, email, pass, "Activo");
            usuarios.add(u);
            u.registrar();
        } else if (op == 2) {
            System.out.print("ID a buscar: "); int id = sc.nextInt();
            int idx = busquedaBinaria(usuarios, id);
            System.out.println(idx != -1 ? usuarios.get(idx) : "Usuario no encontrado.");
        } else if (op == 3) {
            System.out.print("ID a modificar: "); int id = sc.nextInt(); sc.nextLine();
            int idx = busquedaBinaria(usuarios, id);
            if(idx != -1) {
                System.out.print("Nuevo Nombre: "); String nom = sc.nextLine();
                System.out.print("Nuevo Email: "); String email = sc.nextLine();
                System.out.print("Nuevo Password: "); String pass = sc.nextLine();
                System.out.print("Nuevo Estado: "); String est = sc.nextLine();
                usuarios.get(idx).modificar(new Usuario(id, nom, email, pass, est));
            } else { System.out.println("No encontrado."); }
        } else if (op == 4) {
            System.out.println("--- Lista de Usuarios ---");
            for(Usuario u : usuarios) System.out.println(u);
        } else if (op == 5) {
            System.out.print("ID para dar de Baja: "); int id = sc.nextInt();
            int idx = busquedaBinaria(usuarios, id);
            if(idx != -1) {
                usuarios.get(idx).setEstado("Inactivo");
                System.out.println("-> Usuario dado de baja (Inactivo).");
            } else { System.out.println("No encontrado."); }
        }
    }

    public void crudEstaciones(Scanner sc) {
        System.out.println("\n--- ESTACIONES DE TRABAJO ---");
        System.out.println("1. Registrar | 2. Consultar | 3. Modificar | 4. Listar | 5. Baja");
        System.out.print("Seleccione opcion: ");
        int op = sc.nextInt(); sc.nextLine();

        if (op == 1) {
            System.out.print("ID Estacion: "); int id = sc.nextInt(); sc.nextLine();
            if(busquedaBinaria(estaciones, id) != -1) { System.out.println("Error: ID ya existe."); return; }
            System.out.print("Nombre de Estacion: "); String nom = sc.nextLine();
            System.out.print("Ubicacion/Piso: "); String ubi = sc.nextLine();
            EstacionTrabajo e = new EstacionTrabajo(id, nom, ubi, "Disponible");
            estaciones.add(e);
            e.registrar();
        } else if (op == 2) {
            System.out.print("ID a consultar: "); int id = sc.nextInt();
            int idx = busquedaBinaria(estaciones, id);
            System.out.println(idx != -1 ? estaciones.get(idx) : "Estacion no encontrada.");
        } else if (op == 3) {
            System.out.print("ID a modificar: "); int id = sc.nextInt(); sc.nextLine();
            int idx = busquedaBinaria(estaciones, id);
            if(idx != -1) {
                System.out.print("Nuevo Nombre: "); String nom = sc.nextLine();
                System.out.print("Nueva Ubicacion: "); String ubi = sc.nextLine();
                System.out.print("Nuevo Estado (Disponible/Mantenimiento): "); String est = sc.nextLine();
                estaciones.get(idx).modificar(new EstacionTrabajo(id, nom, ubi, est));
            } else { System.out.println("No encontrado."); }
        } else if (op == 4) {
            for(EstacionTrabajo e : estaciones) System.out.println(e);
        } else if (op == 5) {
            System.out.print("ID para dar de Baja: "); int id = sc.nextInt();
            int idx = busquedaBinaria(estaciones, id);
            if(idx != -1) {
                estaciones.get(idx).setEstado("Fuera de Servicio");
                System.out.println("-> Estación dada de baja.");
            } else { System.out.println("No encontrado."); }
        }
    }

    public void crudReservas(Scanner sc) {
        System.out.println("\n--- RESERVAS ---");
        System.out.println("1. Registrar | 2. Consultar | 3. Modificar | 4. Listar | 5. Baja");
        System.out.print("Seleccione opcion: ");
        int op = sc.nextInt(); sc.nextLine();

        if (op == 1) {
            System.out.print("ID Reserva: "); int id = sc.nextInt();
            System.out.print("ID Usuario: "); int idU = sc.nextInt();
            System.out.print("ID Estacion: "); int idE = sc.nextInt(); sc.nextLine();
            
            if(busquedaBinaria(usuarios, idU) == -1 || busquedaBinaria(estaciones, idE) == -1) {
                System.out.println("Error: El usuario o la estación no existen.");
                return;
            }
            
            System.out.print("Fecha (DD/MM/AAAA): "); String fecha = sc.nextLine();
            System.out.print("Hora Inicio (HH:MM): "); String hIn = sc.nextLine();
            System.out.print("Hora Fin (HH:MM): "); String hFin = sc.nextLine();
            
            Reserva r = new Reserva(id, idU, idE, fecha, hIn, hFin, "Confirmada");
            reservas.add(r);
            r.registrar();
        } else if (op == 2) {
            System.out.print("ID Reserva: "); int id = sc.nextInt();
            int idx = busquedaBinaria(reservas, id);
            System.out.println(idx != -1 ? reservas.get(idx) : "Reserva no encontrada.");
        } else if (op == 3) {
            System.out.print("ID Reserva a modificar: "); int id = sc.nextInt(); sc.nextLine();
            int idx = busquedaBinaria(reservas, id);
            if(idx != -1) {
                System.out.print("Nueva Fecha: "); String f = sc.nextLine();
                System.out.print("Nueva Hora Inicio: "); String hi = sc.nextLine();
                System.out.print("Nueva Hora Fin: "); String hf = sc.nextLine();
                System.out.print("Nuevo Estado: "); String est = sc.nextLine();
                reservas.get(idx).modificar(new Reserva(id, 0, 0, f, hi, hf, est));
            } else { System.out.println("No encontrada."); }
        } else if (op == 4) {
            for(Reserva r : reservas) System.out.println(r);
        } else if (op == 5) {
            System.out.print("ID Reserva a Cancelar: "); int id = sc.nextInt();
            int idx = busquedaBinaria(reservas, id);
            if(idx != -1) {
                reservas.get(idx).setEstado("Cancelada");
                System.out.println("-> Reserva Cancelada.");
            } else { System.out.println("No encontrada."); }
        }
    }

    public void crudOrdenes(Scanner sc) {
        System.out.println("\n--- ORDENES DE RESERVA ---");
        System.out.println("1. Registrar | 2. Consultar | 3. Modificar | 4. Listar | 5. Baja");
        System.out.print("Seleccione opcion: ");
        int op = sc.nextInt(); sc.nextLine();

        if (op == 1) {
            System.out.print("ID Orden: "); int id = sc.nextInt();
            System.out.print("ID Reserva asociada: "); int idR = sc.nextInt(); sc.nextLine();
            if(busquedaBinaria(reservas, idR) == -1) {
                System.out.println("Error: La reserva especificada no existe.");
                return;
            }
            System.out.print("Fecha de Emisión: "); String fem = sc.nextLine();
            OrdenReserva o = new OrdenReserva(id, idR, fem, "Emitida");
            ordenes.add(o);
            o.registrar();
        } else if (op == 2) {
            System.out.print("ID Orden: "); int id = sc.nextInt();
            int idx = busquedaBinaria(ordenes, id);
            System.out.println(idx != -1 ? ordenes.get(idx) : "Orden no encontrada.");
        } else if (op == 3) {
            System.out.print("ID Orden a modificar: "); int id = sc.nextInt(); sc.nextLine();
            int idx = busquedaBinaria(ordenes, id);
            if(idx != -1) {
                System.out.print("Nuevo Estado de la Orden: "); String est = sc.nextLine();
                ordenes.get(idx).modificar(new OrdenReserva(id, 0, "", est));
            } else { System.out.println("No encontrada."); }
        } else if (op == 4) {
            for(OrdenReserva o : ordenes) System.out.println(o);
        } else if (op == 5) {
            System.out.print("ID Orden a dar de baja: "); int id = sc.nextInt();
            int idx = busquedaBinaria(ordenes, id);
            if(idx != -1) {
                ordenes.get(idx).setEstado("Anulada");
                System.out.println("-> Orden Anulada.");
            } else { System.out.println("No encontrada."); }
        }
    }
}

// ==========================================
// 6. CLASE PRINCIPAL CON EL MENÚ
// ==========================================
public class JavaCoworking01 { // Modificado de Javacoworking01 a JavaCoworking01
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CoworkingSistema sistema = new CoworkingSistema();
        int opcionPrincipal = 0;

        System.out.println("=========================================================================");
        System.out.println("SISTEMA DE GESTION DE RESERVAS Y ASIGNACION DE ESTACIONES PARA COWORKING");
        System.out.println("=========================================================================");

        do {
            try {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Usuarios");
                System.out.println("2. Estaciones Trabajo");
                System.out.println("3. Reservas");
                System.out.println("4. Ordenes Reserva");
                System.out.println("5. Salir del Sistema");
                System.out.print("Seleccione una opcion (1-5): ");
                
                opcionPrincipal = scanner.nextInt();

                switch (opcionPrincipal) {
                    case 1:
                        sistema.crudUsuarios(scanner);
                        break;
                    case 2:
                        sistema.crudEstaciones(scanner);
                        break;
                    case 3:
                        sistema.crudReservas(scanner);
                        break;
                    case 4:
                        sistema.crudOrdenes(scanner);
                        break;
                    case 5:
                        System.out.println("Saliendo de la plataforma Coworking. ¡Hasta luego!");
                        break;
                    default:
                        System.out.println("[Alerta] Opción inválida. Intente del 1 al 5.");
                }
            } catch (Exception e) {
                System.out.println("[Error] Entrada no válida. Ingrese el tipo de dato correcto.");
                scanner.nextLine(); 
                opcionPrincipal = 0; 
            }
        } while (opcionPrincipal != 5);

        scanner.close();
    }
}
