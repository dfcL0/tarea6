package frc.robot.Interfaces;

//import edu.wpi.first.math.system.plant.DCMotor;

public class ConveyorIOSim implements ConveyorIO {

    //private final DCMotor gearbox;
    public double appliedVolts = 0.0;

    public ConveyorIOSim(){

        //gearbox = DCMotor.getNeo550(1);
    }

    @Override
        public void setSpeed(double dutyCycle) {
            this.appliedVolts = dutyCycle * 12.0;
    }

    @Override
    public void stop() {
        this.appliedVolts = 0.0;
    }
     
    @Override
    public void updateInputs(ConveyorInputs inputs) {

        inputs.velocityRPM = appliedVolts * 500;

    }
    
}
