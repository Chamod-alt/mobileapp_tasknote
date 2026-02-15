class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: TaskViewModel
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTask = findViewById<EditText>(R.id.etTask)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        adapter = TaskAdapter { task ->
            viewModel.deleteTask(task)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        viewModel = ViewModelProvider(this)[TaskViewModel::class.java]

        viewModel.tasks.observe(this) {
            adapter.submitList(it)
        }

        btnSave.setOnClickListener {
            viewModel.addTask(etTask.text.toString())
            etTask.text.clear()
        }
    }
}
