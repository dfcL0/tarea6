package frc.robot.configuration;

import com.stzteam.mars.builder.Environment;
import com.stzteam.mars.builder.Environment.RunMode;
import com.stzteam.mars.builder.Injector;
import com.stzteam.mars.operator.ControllerOI;
import com.stzteam.mars.operator.PS5OI;
import com.stzteam.mars.operator.XboxOI;

import frc.robot.Conveyor;
import frc.robot.Interfaces.ConveyorIO;
import frc.robot.Interfaces.ConveyorIOFallback;
import frc.robot.Interfaces.ConveyorIOSim;
import frc.robot.Interfaces.ConveyorIOSparkMax;

public class Manifest {

    public enum ControllerType {
        PS5, 
        XBOX   //controles a usar 
    }

    public static final RunMode CURRENT_MODE = RunMode.REAL;
    // definir si vamos a usar simulación o motores reales

    // puertos y tipo de control 
    private static final int DRIVER_PORT = 0;
    private static final int OPERATOR_PORT = 1;
    
    public static final ControllerType DRIVER_CONTROLLER = ControllerType.XBOX;
    public static final ControllerType OPERATOR_CONTROLLER = ControllerType.XBOX;

    //subsistemas que tenemos 
    public static final boolean HAS_CONVEYOR = true;   

    static{Environment.setMode(CURRENT_MODE);}

        //construir control
    public static class ControlsBuilder {

        //para driver 
        public static ControllerOI buildDriver(){
            return DRIVER_CONTROLLER == ControllerType.PS5
            ? new PS5OI(DRIVER_PORT)   //if driver controller = PS5, return new PS5 in driver port
            : new XboxOI(DRIVER_PORT);       //else, return new Xbox in driver port                                         
        }

        // para operator 
        public static ControllerOI buildOperator(){
            return OPERATOR_CONTROLLER == ControllerType.PS5
            ? new PS5OI(OPERATOR_PORT)
            : new XboxOI(OPERATOR_PORT);
        }

    }

    // injector decide si se usa sim, real o fallback 
    public static Conveyor buildConveyor (){
        ConveyorIO io = Injector.createIO(HAS_CONVEYOR, ConveyorIOFallback:: new, ConveyorIOSparkMax::new, ConveyorIOSim::new);
        return new Conveyor(io);
    }


}
