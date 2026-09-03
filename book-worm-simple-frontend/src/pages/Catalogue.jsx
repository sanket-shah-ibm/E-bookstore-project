import { useEffect, useMemo, useState } from 'react';
import { Search, SlidersHorizontal } from 'lucide-react';
import { api, errorMessage } from '../api';
import BookCard from '../components/BookCard';

const categories = ['All', 'Romance', 'Mystery', 'Science Fiction', 'Fantasy', 'Historical', 'Biography', 'Self Help', 'Memoir', 'Travel', 'Cooking', 'Children', 'Young Adult', 'Comics & Graphic Novels', 'Poetry', 'Drama', 'Science', 'Philosophy', 'Religion', 'Language Learning'];

export default function Catalogue() {
  const [books, setBooks] = useState([]);
  const [search, setSearch] = useState('');
  const [category, setCategory] = useState('All');
  const [format, setFormat] = useState('');
  const [showFilters, setShowFilters] = useState(false);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    const timer = setTimeout(async () => {
      setLoading(true);
      setError('');
      try {
        const { data } = await api.get('/books', { params: { search: search || undefined, category: category === 'All' ? undefined : category } });
        setBooks(data);
      } catch (requestError) {
        setError(errorMessage(requestError));
      } finally {
        setLoading(false);
      }
    }, 250);
    return () => clearTimeout(timer);
  }, [search, category]);

  const filtered = useMemo(() => (format ? books.filter((book) => book.format === format) : books), [books, format]);

  return <main className="catalog-layout">
    <aside className="sidebar">
      <div className="mobile-category-label">Categories</div>
      {categories.map((item) => <button key={item} className={category === item ? 'active' : ''} onClick={() => setCategory(item)}>{item}</button>)}
    </aside>
    <section className="catalog-content">
      <button className="mobile-filter-button" type="button" onClick={() => setShowFilters((value) => !value)}><SlidersHorizontal size={18}/>{showFilters ? 'Hide filters' : 'Filters'}</button>
      <div className={`filters ${showFilters ? 'mobile-open' : ''}`}>
        <label className="search-box"><span>Search what you want to read here</span><div><input value={search} onChange={(event) => setSearch(event.target.value)} placeholder="Search"/><Search size={18}/></div></label>
        <label className="optional-filter"><span>Language</span><select><option>All</option><option>English</option></select></label>
        <label className="optional-filter"><span>Format</span><select value={format} onChange={(event) => setFormat(event.target.value)}><option value="">All</option><option>Paperback</option><option>Hardcover</option><option>eBook</option></select></label>
        <label className="optional-filter"><span>Price Range</span><select><option>All</option></select></label>
        <label className="optional-filter"><span>Sort by</span><select><option>Relevance</option></select></label>
      </div>
      {loading && <p className="state">Loading books…</p>}
      {error && <p className="error state">{error}</p>}
      {['Recommended for You', 'Bestsellers this Month', 'New Launches'].map((section) => { const list = filtered.filter((book) => book.section === section); return list.length ? <div className="book-section" key={section}><h2>{section}</h2><div className="book-grid">{list.map((book) => <BookCard key={book.id} book={book}/>)}</div></div> : null; })}
      {!loading && !filtered.length && <p className="state">No books match your filters.</p>}
    </section>
  </main>;
}
