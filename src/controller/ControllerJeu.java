package controller;

public class ControllerJeu {
    private model.Jeu modelJeu;

    public ControllerJeu(model.Jeu modelJeu){
        this.modelJeu = modelJeu;
    }

    public void updateTimer() {
        modelJeu.updateTimer();
    }

    public String getTime() {
        return modelJeu.getTime();
    }

    public int getLevel(){
        return modelJeu.getLevel();
    }
}
