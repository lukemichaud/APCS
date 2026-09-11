public class Rectangle {
    // attributes/instance variables
    private int length;
    private int width;

    //constructor
    public Rectangle(){
        length = 0;
        width = 0;
    }
    public Rectangle(int x, int y){
        length = x;
        width = y;
    }

    public double calcArea(){
        return length*width;
    }

    public int calcPerimeter(){
        return length+length+width+width;
    }

    //getters and setters, accessors and mutators
    public int getLength(){
        return length;
    }
    public void setLength(int l){
        if(l>0){
            length = l;
        }        
    }

    public int getWidth(){
        return width;
    }
    public void setWidth(int w){
        if(w>0){
            width = w;
        }
    }
}
