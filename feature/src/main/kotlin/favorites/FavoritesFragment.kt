package favorites

class FavoritesFragment : Fragment() {

    private val viewModel: FavoritesViewModel by viewModel()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CoursesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_favorites, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        recyclerView = view.findViewById(R.id.favoritesRecyclerView)
        adapter = CoursesAdapter { }
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        lifecycleScope.launch {
            val list: List<FavoriteEntity> = viewModel.getFavorites()
            adapter.submitList(list.map { fav ->
                CourseDto(
                    id = fav.id,
                    title = fav.title,
                    text = fav.text,
                    price = fav.price,
                    rate = fav.rate,
                    startDate = fav.startDate,
                    hasLike = true,
                    publishDate = fav.publishDate
                )
            })
        }
    }
}