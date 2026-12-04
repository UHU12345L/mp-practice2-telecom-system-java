package libClases;

public class ClienteInternetMovil extends ClienteMovil implements Facturable {
	private float gigas;
	private static float precioGigas=10f;
	private static float precioGigaExtra=1f;
	
	//	public ClienteMovil(String nif, String nom, Fecha fNac, Fecha fAlta, Fecha fPermanencia, float minutosHablados, float precioMinuto) {

	public ClienteInternetMovil(String nif, String nom, Fecha fNac, Fecha fAlta, Fecha finContrato, float minutos, float precioMinuto, int gigasConsumidos) {
		super(nif, nom, fNac, fAlta, finContrato, minutos, precioMinuto);
		this.gigas=gigasConsumidos;
	}
	
	public ClienteInternetMovil(String nif, String nom, Fecha fNac, float minutos, float precioMinuto, int gigasConsumidos) {
		//no tengo fPermanencia, por defecto 1 año después de fAlta
		super(nif, nom, fNac, minutos, precioMinuto);
		this.gigas=gigasConsumidos;
	}


	public ClienteInternetMovil(ClienteInternetMovil c) {
		super(c);
		this.gigas=c.gigas;
	}
	
	
	public void setGigas(float gigas){
        this.gigas=gigas;
    }
	
    public float facturaInternet() {
    	float total= precioGigas;
    	if(gigas>15f) {
    		total+=(gigas-15f)*precioGigaExtra;
    	}
    	return total;
    }
	
    @Override
    public float factura() {
    	return facturaInternet()+super.factura();
    }
    @Override
    public String toString() {
    	return super.toString()+" "+gigas+" "+ precioGigas+" "+precioGigaExtra+"-->"+facturaInternet() +" total: "+facturaInternet()+ "+" +super.factura()+"="+ factura();
    }
    
    @Override
    public void ver() {
		System.out.println(this);
    }
    
    @Override
    public Object clone() {
    	return new ClienteInternetMovil(this);
    }
	
    @Override
    public boolean equals(Object o) {
    	return o instanceof ClienteInternetMovil && getNIF().equals(((Cliente)o).getNIF());
    }
    
    
}