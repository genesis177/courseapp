package home

class HomeFragment : Fragment() {

    private val viewModel: HomeViewModel by viewModel()
    private lateinit var recyclerView: RecyclerView
    private lateinit var sortButton: Button
    private lateinit var adapter: CoursesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        recyclerView = view.findViewById(R.id.coursesRecyclerView)
        sortButton = view.findViewById(R.id.sortButton)

        adapter = CoursesAdapter { course ->
            viewModel.addToFavorites(course)
        }
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        lifecycleScope.launch {
            viewModel.courses.collectLatest { courses ->
                adapter.submitList(courses)
            }
        }

        sortButton.setOnClickListener {
            viewModel.sortCourses()
        }
    }
}