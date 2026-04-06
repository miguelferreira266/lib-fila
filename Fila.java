package fila;

public class Fila<T> {
    private static class No<E> { E v; No<E> nx; No(E v){ this.v=v; } }
    private No<T> ini, fim; private int tam;
    public void insert(T v){ No<T> n=new No<>(v); if(fim==null){ ini=fim=n; } else { fim.nx=n; fim=n; } tam++; }
    public T remove(){ if(isEmpty()) throw new IllegalStateException("Fila vazia"); T v=ini.v; ini=ini.nx; if(ini==null) fim=null; tam--; return v; }
    public T head(){ if(isEmpty()) throw new IllegalStateException("Fila vazia"); return ini.v; }
    public boolean isEmpty(){ return ini==null; }
    public int size(){ return tam; }
    public void clear(){ ini=fim=null; tam=0; }
    @Override public String toString(){ StringBuilder sb=new StringBuilder("[frente -> "); for(No<T> n=ini;n!=null;n=n.nx){ sb.append(n.v); if(n.nx!=null) sb.append(", "); } return sb.append(" <- fim]").toString(); }
}