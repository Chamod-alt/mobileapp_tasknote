class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = TaskDatabase.getDatabase(application).taskDao()

    val tasks: LiveData<List<TaskEntity>> = dao.getAllTasks()

    fun addTask(title: String) {
        // 🔐 Secure coding: Input validation
        if (title.isBlank()) return

        viewModelScope.launch {
            dao.insert(TaskEntity(title = title))
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            dao.delete(task)
        }
    }
}
