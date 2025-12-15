package smart_home.interfaces;

public interface PerformanceMonitor {
    void monitorCPU();
    void monitorGPU();
    void alertOverheat();
}
