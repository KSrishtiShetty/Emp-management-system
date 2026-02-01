const BASE_URL = "http://localhost:8080";



// Add Employee
function addEmployee() {
    const employee = {
        name: document.getElementById("name").value,
        dname: document.getElementById("dname").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value,
        salary: document.getElementById("salary").value,
        age: document.getElementById("age").value
    };

    fetch(`${BASE_URL}/qspiders/employees`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(employee)
    })
    .then(res => res.json())
    .then(data => display(data))
    .catch(err => console.error(err));
}

// Get Employee By ID
function getEmployeeById() {
    const id = document.getElementById("empId").value;

    fetch(`${BASE_URL}/qspiders/employees/${id}`)
    .then(res => res.json())
    .then(data => display(data))
    .catch(err => console.error(err));
}

// Get All Employees
function getAllEmployees() {
    fetch(`${BASE_URL}/qspiders/employee/getAll`)
    .then(res => res.json())
    .then(data => display(data))
    .catch(err => console.error(err));
}

// Sort by Salary
function getEmployeesBySalary() {
    fetch(`${BASE_URL}/qspiders/employee/search`)
    .then(res => res.json())
    .then(data => display(data))
    .catch(err => console.error(err));
}

// Filter By Name
function filterByName() {
    const name = document.getElementById("searchName").value;

    fetch(`${BASE_URL}/qspider/employee/filter/${name}`)
    .then(res => res.json())
    .then(data => display(data))
    .catch(err => console.error(err));
}

// Delete Employee
function deleteEmployee() {
    const id = document.getElementById("deleteId").value;

    fetch(`${BASE_URL}/qspiders/employee/delete/${id}`, {
        method: "DELETE"
    })
    .then(res => res.text())
    .then(data => display(data))
    .catch(err => console.error(err));
}

function updateEmployee()
{
	
	const employee = {
	        name: document.getElementById("name").value,
	        dname: document.getElementById("dname").value,
	        email: document.getElementById("email").value,
	        password: document.getElementById("password").value,
	        salary: document.getElementById("salary").value,
	        age: document.getElementById("age").value
	    };
	
	

	    fetch(`${BASE_URL}/qspiders/employee`, {
	        method: "PUT",
			headers: { "Content-Type": "application/json" },
				        body: JSON.stringify(employee)
						
	    })
	    .then(res => res.json())
	    .then(data => display(data))
	    .catch(err => console.error(err));
}

// Display result
function display(data) {
    document.getElementById("result").textContent =
        JSON.stringify(data, null, 2);
}
