package libClases;
import java.util.Scanner;

public class Empresa implements Cloneable, Proceso, Facturable{
	private Cliente[]listaClientes;
	private int nClientes;
	private int nMaxClientes=10; //si nClientes>nMaxClientes hago nMaxClientes*2
	
	public Empresa() {
		this.listaClientes = new Cliente [nMaxClientes];
		nClientes=0;
	}
	private int buscarCliente(String dni) {
		//existe devueve pos lista sino devuelve -1
		boolean existe=false;
		int i=0;
		while(i<nClientes && !existe) {
			if(listaClientes[i].getNIF().equals(dni)) {
				existe=true;
			}else {
				i++;
			}
			
		}
		if(!existe) return -1;
		
		return i;
	}
	
	public int getN() {
		return nClientes;
	}
	
	public int nClienteMovil() {
		int nClienteMovil=0;
		for(int i=0; i<nClientes;i++) {
			if(listaClientes[i] instanceof ClienteMovil) {
				nClienteMovil++;
			}
		}
		return nClienteMovil;
	}
	
	public void alta(Cliente cli) {
		if(cli==null || buscarCliente(cli.getNIF())!=-1) {
			return;
		}
		listaClientes[nClientes++]=cli;
		
		if(nClientes==listaClientes.length) {
			Cliente[] tmp=new Cliente[listaClientes.length*2];
			for(int i=0;i<listaClientes.length; i++) {
				tmp[i]=listaClientes[i];
			}
			listaClientes=tmp;
			
		}
	}
	
	public void alta() {
		//verificar existe cliente
		Scanner s = new Scanner(System.in);
        String dni;
        System.out.println("DNI: ");
        dni = s.nextLine(); 
        int pos=this.buscarCliente(dni); //i=pos del cliente

      //cliente existe, dar de alta
        if(pos!=-1) { 
            System.out.println("Ya existe un cliente con ese DNI");
            System.out.println(listaClientes[pos]);
        }
        else { //pedir datos del nuevo cliente
            Cliente c = null;
            String nombre;
            Fecha fNac, fAlta;
            float minutosHablados;
            System.out.println("Nombre: ");
            nombre = s.nextLine();
            System.out.println("Fecha de Nacimiento: ");
            fNac = Fecha.pedirFecha();
            System.out.println("Fecha de Alta: ");
            fAlta = Fecha.pedirFecha();
            System.out.println("Minutos que habla al mes: ");
            minutosHablados = s.nextFloat();
            System.out.println("Indique tipo de cliente (1-Movil, 2-Tarifa Plana): ");
            int tipo;
            tipo=s.nextInt();
            //crear segun cliente movil o tarifa plana
            if(tipo==1) {
                System.out.println("Precio por minuto: ");
                float precio;
                precio=s.nextFloat();
                System.out.println("Fecha fin permanencia: ");
                Fecha FPer = Fecha.pedirFecha();
                c = new ClienteMovil(dni, nombre, fNac, fAlta, FPer, minutosHablados, precio);
            }
            else if (tipo==2) {
                String nacionalidad;
                System.out.print("Nacionalidad: ");
                nacionalidad = s.nextLine();
                c = new ClienteTarifaPlana(dni, nombre, fNac, fAlta, minutosHablados, nacionalidad);
            }

            alta(c);

        }

    }
	
	
	
	public void baja(String dni) {
		Scanner s = new Scanner(System.in);
		int pos=buscarCliente(dni);
		if(pos!=-1) {
			//pedir confirmacion si quiere eliminar
			System.out.println(listaClientes[pos]);
	        System.out.print("¿Seguro que desea eliminarlo (s/n)? ");
	        String respuesta = s.nextLine();
			
	        if(respuesta.equalsIgnoreCase("s")) {
	        	String nombre=listaClientes[pos].getNombre();
	        	for(int i=pos;i<nClientes-1;i++) {
					listaClientes[i]=listaClientes[i+1];
				}
				nClientes--;
				
				if(nClientes<listaClientes.length/2) {
					Cliente[]tmp=new Cliente[listaClientes.length/2];
					for(int i=0; i<nClientes;i++) {
						tmp[i]=listaClientes[i];
					}
					listaClientes=tmp;
				}
				
				System.out.println("El cliente " +nombre+" con nif "+dni+" ha sido eliminado");
	        } else {
	        	System.out.println("El cliente con nif "+dni+" no se elimina");
	        }
			
		}
		
	}
	
	public void baja() {
		    Scanner s = new Scanner(System.in);
		    System.out.print("Introduzca nif cliente a dar de baja: ");
		    String dni = s.nextLine();
		    baja(dni); 
		
	}
	
	public void descuento(int desc) {
		for(int i=0; i<nClientes;i++) {
			if(listaClientes[i]instanceof ClienteMovil) {
				ClienteMovil c=(ClienteMovil)listaClientes[i];
				float precioNuevo=c.getPrecioMinuto()*(100-desc)/100;
				c.setPrecioMinutos(precioNuevo);
			}
		}
	}
	
	@Override
	public void ver() {
		System.out.println(this);
	}
	
	/*@Override
	public float factura() {
		float total=0;
		for(int i=0; i<nClientes; i++) {
			if(listaClientes[i] instanceof ClienteMovil) {
				ClienteMovil cm=(ClienteMovil) listaClientes[i];
				total=total+cm.factura();
			}else if(listaClientes[i] instanceof ClienteTarifaPlana) {
				ClienteTarifaPlana cp=(ClienteTarifaPlana) listaClientes[i];
				total=total+cp.factura();
			}
		}
		return total;
	}*/
	
	public float factura() {//factura global de todos los clientes
		float total=0;
		
		for(int i=0;i<nClientes;i++) {
			total=total+listaClientes[i].factura();
		}	
		return total;
	}
	
	/*
	COPIAR SOLO LOS INT y ambas compartirian mismo string
	public Object clone() {
    Object obj = null;
    try {
        obj = super.clone();  
    } catch (CloneNotSupportedException ex) { }
    return obj;
}*/
	@Override
	public Object clone() {
		Empresa obj=null;
		try {
			obj=(Empresa) super.clone();
			obj.listaClientes=listaClientes.clone();
			for (int i=0; i<nClientes;i++) {
				obj.listaClientes[i]=(Cliente)listaClientes[i].clone();
			}
		}catch(CloneNotSupportedException ex) {
			System.out.println("No ha soportado el clone");
		}
		return (Object)obj;
	}

	
	@Override 
	public String toString() {
		String mostrar="";
		for(int i=0; i<nClientes;i++) {
			mostrar=mostrar+listaClientes[i]+"\n";
		}
		return mostrar;
	}
	
	
	public void totalMayorFacturaPorTipo() {
		int contarContratosMovil=0;
		int contarContratosTarifa=0;
		int contarContratosInternet=0;
		
		float maximaFactura=0f;
		float maximoFacturaMovil=0f;
		float maximoContratosTarifa=0f;
		float maximoContratosInternet=0f;
		
		int i=0;
		
		while (i<nClientes){
			
			if(listaClientes[i] instanceof ClienteInternetMovil) {
				contarContratosInternet++;
				maximoContratosInternet=maximoContratosInternet+listaClientes[i].factura();
			} 
			
			else if(listaClientes[i] instanceof ClienteMovil) {
				contarContratosMovil++;
				maximoFacturaMovil=maximoFacturaMovil+listaClientes[i].factura();
			} 
			
			else if(listaClientes[i] instanceof ClienteTarifaPlana) {
				contarContratosTarifa++;
				maximoContratosTarifa=maximoContratosTarifa+listaClientes[i].factura();

			} 
			
			i++;
		}
		
		String tipoMayor= "";
		
		if(maximoFacturaMovil>maximaFactura) {
			tipoMayor="ClienteInternetMovil";
			maximaFactura=maximoFacturaMovil;
		}
		
		if(maximoContratosTarifa>maximaFactura) {
			tipoMayor="ClienteTarifaPlana";
			maximaFactura=maximoContratosTarifa;
		}
		
		if(maximoContratosInternet>maximaFactura) {
			tipoMayor="ClienteInternetMovil";
			maximaFactura=maximoContratosInternet;
		}
		
		System.out.println("El mayor total por tipi de contrato es el de "+tipoMayor+ " con un acumulado de "+ maximaFactura);
		
	}
	
	public void mostrarClientesRecomendados() {
		float maxFacturaPlana=0f;
		float maxFacturaMovil=0f;
		
		for (int i=0; i<nClientes; i++) {
			if(listaClientes[i] instanceof ClienteMovil&& !(listaClientes[i] instanceof ClienteInternetMovil)) {
				float facturaMovil=listaClientes[i].factura();
				if(facturaMovil>maxFacturaMovil) {
					maxFacturaMovil=facturaMovil;
				}
			}else if(listaClientes[i] instanceof ClienteTarifaPlana) {
				float facturaPlana=listaClientes[i].factura();
				if(facturaPlana>maxFacturaPlana) {
					maxFacturaPlana=facturaPlana;
				}
			}
		}
		
		for (int i=0; i<nClientes; i++) {
			if(listaClientes[i] instanceof ClienteMovil&& !(listaClientes[i] instanceof ClienteInternetMovil)) {
				if(listaClientes[i].factura()==maxFacturaMovil) {
					listaClientes[i].ver();
				}
			}else if(listaClientes[i] instanceof ClienteTarifaPlana) {
				if(listaClientes[i].factura()==maxFacturaPlana) {
					listaClientes[i].ver();
				}
			}
		}	
	}
	
	public static void portarClientesTPUmbral(Empresa e1, Empresa e2, double umbral){
		for (int i=0; i<e2.nClientes;i++) {
			
			Cliente clientee2=e2.listaClientes[i];
			if(clientee2 instanceof ClienteTarifaPlana) {
				if(clientee2.factura()<umbral) {
					e1.alta(clientee2);
					e2.baja(clientee2.getNIF());
					i--;
				}
			}
		}
	}
	
	@Override
    public boolean equals(Object o){
		if(!(o instanceof Empresa)) return false;
		Empresa e=(Empresa)o;
		
		if(this.nClientes!= e.nClientes) {
			return false;
		}
		
		boolean encontrado=false;

		for(int i=0; i<nClientes;i++) {
			for(int j=0; j<e.nClientes; j++) {
				encontrado=true;
				break;
			}
		}
		
		if(!encontrado) {
			return true;
		} 	
	
	return true;
	}
	
	public void descontar(String nombreEmpresa, int año, float descuentoCentimos) {
	    // Recorrer todos los clientes
	    for(int i = 0; i < nClientes; i++) {
	        // Verificar que sea ClienteMovil (o ClienteInternetMovil que hereda de él)
	        if(listaClientes[i] instanceof ClienteMovil) {
	            ClienteMovil cm = (ClienteMovil)listaClientes[i];
	            
	            // Verificar que se haya dado de alta en el año especificado
	            if(cm.getFechaAlta().getAnio() == año) {
	                // Aplicar descuento: restar céntimos al precio por minuto
	                float precioActual = cm.getPrecioMinuto();
	                float descuentoEuros = descuentoCentimos * 0.01f;  // Convertir céntimos a euros
	                float precioNuevo = precioActual - descuentoEuros;
	                
	                // Asegurar que el precio no sea negativo
	                if(precioNuevo < 0) {
	                    precioNuevo = 0;
	                }
	                
	                cm.setPrecioMinutos(precioNuevo);
	            }
	        }
	    }
	}
}
