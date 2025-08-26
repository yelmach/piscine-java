public abstract class RacletteDecorator implements Raclette {
    Raclette raclette;

    public RacletteDecorator(Raclette raclette) {
        this.raclette = raclette;
    }
    
    @Override
    public int getCalories() {
        return raclette.getCalories();
    }

    @Override
    public String getIngredients() {
        return raclette.getIngredients();
    }
}