//módulo
package frc.robot;

import java.util.function.Supplier;

import com.stzteam.forgemini.io.NetworkIO;
import com.stzteam.mars.models.SubsystemBuilder;
import com.stzteam.mars.models.Telemetry;
import com.stzteam.mars.models.singlemodule.ModularSubsystem;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Interfaces.ConveyorIO;
import frc.robot.Interfaces.ConveyorIO.ConveyorInputs;
import frc.robot.configuration.KeyManager;

public class Conveyor extends ModularSubsystem<ConveyorInputs, ConveyorIO> implements ConveyorCommands { //primero terminar request para que se cree ConveyorCommands 

    public Conveyor(ConveyorIO io){
        super(SubsystemBuilder.<ConveyorInputs, ConveyorIO>setup()
        .key(KeyManager.CONVEYOR_KEY) //crear en key manager
        .hardware(io, new ConveyorInputs())
        .request(new ConveyorRequest.Idle())
        .telemetry(new ConveyorTelemetry())
        );

        setDefaultCommand(runRequest(() -> new ConveyorRequest.Idle())); //poner comando por defecto
    }
    

    //reportar estado (redundante)
    @Override
    public ConveyorInputs getState(){
        return inputs;
    }

    //definir control para módulo (redundante)
    @Override
    public Command setControl(Supplier<ConveyorRequest> request){
        return runRequest(request);
    }

    @Override 
    public void absolutePeriodic(ConveyorInputs data){
        //cálculos quedan en la IO pero puede usarse de ser necesario
    }

    @Override
    public void simulationPeriodic(){
        //tampoco es necesario porque ya está en nuestra IO
    }



    //telemetría, manda datos a la red para que sean visualizados   
    public static class ConveyorTelemetry extends Telemetry<ConveyorInputs>{

        private static final String VOLTAGE_CONVEYOR_KEY = "Voltage";
        private static final String VELOCITY_CONVEYOR_KEY = "Velocity";

        @Override
        public void telemeterize(ConveyorInputs data) {
            NetworkIO.set(KeyManager.CONVEYOR_KEY, VOLTAGE_CONVEYOR_KEY, data.appliedVolts);
            NetworkIO.set(KeyManager.CONVEYOR_KEY, VELOCITY_CONVEYOR_KEY, data.velocityRPM);
        }  
        
    }   



    
}
