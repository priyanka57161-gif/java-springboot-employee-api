@GetMapping("/{id}")
public Employee getEmployeeById(@PathVariable Long id) {
    return employeeService.getEmployeeById(id);
}

@DeleteMapping("/{id}")
public String deleteEmployee(@PathVariable Long id) {
    boolean deleted = employeeService.deleteEmployee(id);
    return deleted ? "Employee deleted successfully" : "Employee not found";
}