const API_URL = "http://localhost:8181/tasks";

async function loadTasks() {

    const response = await fetch(API_URL);

    const tasks = await response.json();

    const taskList = document.getElementById("taskList");

    taskList.innerHTML = "";

    tasks.forEach(task => {

        const li = document.createElement("li");

        li.innerHTML = `

            <div style="
                display:flex;
                align-items:center;
                gap:12px;
            ">

                <button onclick="toggleTask(${task.id})">

                    ${task.completed ? '✔' : '○'}

                </button>

                <span class="${task.completed ? 'completed' : ''}">

                    ${task.title}

                </span>

            </div>

            <div class="task-buttons">

                <button onclick="editTask(${task.id}, '${task.title}')">
                    Edit
                </button>

                <button onclick="deleteTask(${task.id})">
                    Delete
                </button>

            </div>
        `;

        taskList.appendChild(li);
    });
}

async function addTask() {

    const input = document.getElementById("taskInput");

    const taskTitle = input.value;

    if(taskTitle.trim() === "") {
        return;
    }

    await fetch(API_URL, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({
            title: taskTitle,
            completed: false
        })
    });

    input.value = "";

    loadTasks();
}

async function deleteTask(id) {

    await fetch(`${API_URL}/${id}`, {

        method: "DELETE"
    });

    loadTasks();
}

async function toggleTask(id) {

    await fetch(`${API_URL}/${id}`, {

        method: "PUT"
    });

    loadTasks();
}

async function editTask(id, oldTitle) {

    const newTitle = prompt(
        "Edit Task",
        oldTitle
    );

    if(newTitle === null || newTitle.trim() === "") {
        return;
    }

    await fetch(`${API_URL}/edit/${id}`, {

        method: "PUT",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({
            title: newTitle
        })
    });

    loadTasks();
}

loadTasks();