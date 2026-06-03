package frc.robot.Interfaces;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

public class ConveyorIOSparkMax implements ConveyorIO {

    private SparkMax conveyorMotor;

    public ConveyorIOSparkMax() {
        this.conveyorMotor = new SparkMax(1, MotorType.kBrushless);
        var config = new SparkMaxConfig();

        config.idleMode(IdleMode.kCoast); // setear motor en coast
        conveyorMotor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters); //aplicar config
    }

    @Override
    public void setSpeed(double dutyCycle) {
        this.conveyorMotor.set(dutyCycle);
    }

    @Override
    public void stop() {
        this.conveyorMotor.stopMotor();
    }

    @Override
    public void updateInputs(ConveyorInputs inputs) {
        inputs.appliedVolts = conveyorMotor.getAppliedOutput() * conveyorMotor.getBusVoltage();
        inputs.velocityRPM = conveyorMotor.getEncoder().getVelocity();
    }
    
}
