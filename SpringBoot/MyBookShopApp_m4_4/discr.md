  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.1.1/jquery.min.js"></script>
  <script type="text/javascript">
      скрипт который прослушивает событие о нажатии и выполняет необходимый метод
   в знгачении локальной переменной будет то что мы выбрали при выборе языка en, ru
    $(document).ready(function (){
      $("#locales").change(function (){
        var selectedOption = $("#locales").val();
        if(selectedOption != ''){
          window.location.replace('?lang='+selectedOption);
        }
      });
    });
  </script>

3.3 Standard Dialect — Синтаксис, Операторы
Standard Dialect
Thymeleaf атрибуты начинаются с сочетания th:, которое называется
префиксом диалекта, и это означает, что все теги, атрибуты
и, соответственно, выражения, обрабатываемые этим диалектом,
будут начинаться с такого префикса.

Простые выражения:
Variable Expressions: ${...} - для вставки нового текста
• Selection Variable Expressions: *{...} при заполнения данными объекта формы (логин, пароль)
• Message Expressions: #{...} выраж. сообщения (локализация контента букшопа)
• Link URL Expressions: @{...} для указания ЮРЛ выражения после отправки формы
• Fragment Expressions: ~{...} можем выделять куски разметки и передавать их в качестве аргументов

Помимо приведённых выше конструкций, мы можем пользоваться
в выражениях основными литералами, типичными для большинства
языков программирования
• Текст: 'one text', 'Another one!',…
• Числа: 0, 34, 3.0, 12.3,…
• Логические литералы: true, false
• Null : null

Message Expressions дают возможность связать контент, отображаемый
в разметке шаблона, со свойствами, которые мы можем определить
в property файлах:
нужно отобр серверное время на сайте (часть сообщ. статическая, а часть динамическая):
-динамическая часть часть будет прибавляться при каждом переходе на страницу:

some.property file ->
welcome.message=What a lovely day today: {0} !
markup ->
<p th:utext="#{welcome.message}">What a lovely day today: </p>
markup ->
<p th:text="#{welcome.message(${today})}">
What a lovely day today: 14 march 1992 !
</p>

В message.properties добавим:
searchbar.placeholder=current server time: {0} для того чтобы за индексом 0 появилось значение, нам нужно добавить атрибут  в модель:
в public class MainPageController {

    @GetMapping("/main")
    public String mainPage(Model model){
        model.addAttribute("bookData", bookService.getBooksData());
        model.addAttribute("searchPlaceholder","new search placeholder");
        model.addAttribute("serverTime", new SimpleTimeFormat("hh:mm:ss").format(new Date()));
        return "index";
    }
используя синтаксис как буд то мы вызываем методж м ы можем указать для выраж. сообщ-ия в качестве аргумента переменную с серверное время:
index:
   <div class="search">
                <form class="form form_search" action="#" method="post" data-searchlimit="20">
                  <input class="search-input" id="query" name="query" type="text"
                         th:placeholder="#{searchbar.placeholder(${serverTime})}"
                         placeholder="Search over 30 million book titles" value=""/>
                  <button class="search-button" type="submit" name="search" id="search">Поиск
                  </button>
                </form>
              </div>

          Variables ${. . .}
          В качестве значения выражения переменной мы можем указывать
          текст, цифры и другие литералы, а также объекты.
          Для того, чтобы иметь доступ к свойствам переданного объекта,
          мы можем воспользоваться следующими вариантами
          //Доступ к свойствам при помощи dot-notation.
          ${person.father.name}
          //Доступ к свойствам при помощи скобок ([])
          ${person['father']['name']}
          //Если объект является Map, можно смешивать dot и скобки.
          ${countriesByCode.ES}
          ${personsByName['Stephen Zucchini'].age}
          //Доступ по индексу и dot notation
          ${personsArray[0].name}
          //Вызов метода с и без аргументов
          ${person.createCompleteName()}
          ${person.createCompleteNameWithSeparator('-')}

          В message.properties добавим несколько динамических полей:
          searchbar.placeholder= {1} {2} time: {0}
          для динам сообщ 1 добавим свойство:           searchbar.placeholderTextPart1=Curent
          для 2 части определим новый атрибут моджели и назавем плесхолдерпарт2 и в качестве значения передадим текст сервер, можем перечислить новые свойстыва в качестве аргусента
Динамический контекст будет подставлятся в соответств. индексы:
в public class MainPageController {

    @GetMapping("/main")
    public String mainPage(Model model){
        model.addAttribute("bookData", bookService.getBooksData());
        model.addAttribute("searchPlaceholder","new search placeholder");
        model.addAttribute("serverTime", new SimpleTimeFormat("hh:mm:ss").format(new Date()));
        model.addAttribute("placeText2", "SERVER ");

        return "index";
    }

            <div class="Header-search">
              <div class="search">
                <form class="form form_search" action="#" method="post" data-searchlimit="20">
                  <input class="search-input" id="query" name="query" type="text"
                         th:placeholder="#{searchbar.placeholder($serverTime),#{searchbar.placeText1},#{searchbar.placeText2}"
                         placeholder="Search over 30 million book titles" value=""/>
                  <button class="search-button" type="submit" name="search" id="search">Поиск
                  </button>
                </form>
              </div>
            </div>
          </div>
обратимся к списку книг как массиву, вызывав букдата, :
 <div class="Card-content">
                      <strong class="Card-title"><a href="#" th:text="${bookData[0]['title']}">Техника</a>
                      </strong>
                      <div class="Card-description">Кондратенко Александр Петрович
                      </div>
                      <div class="Card-cost"><span class="Card-priceOld">₽500.00</span><span class="Card-price">₽390.00</span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>

          Expression objects
          Для придания гибкости при составлении выражений в Thymeleaf
          используется большое количество Expression-объектов, доступ
          к которым осуществляется с помощью символа #
          Базовые:
          #ctx
          #vars
          #locale
          #request
          #response
          #session
          #servletContext
          ***************************
          К служебным, т. е. к expression utility объектам, относятся те объекты,
          которые представляют различные вспомогательные методы:
          #execInfo (инф о шаблоне)
          #messages для работы с сообщениящ
          #uris
          #conversions для конвертирования типов
          #dates, #calendars работа с датами
          #numbers, #strings работа с числами, строками
          #objects, #bools работа с логич. объектами
          #arrays, #lists обраб. массивов данных
          #sets, #maps
          #aggregates, #ids метожды для агрегирования объектов колекций, ids работает с элементами которые могут повторятся

3.4 Standart Dialect — Циклы, Условия
Selection variable *{. . .} оно выполняется только над выбр. объектом , а не над контекстом целиком
Выражения-переменные можно записывать не только при помощи
синтаксиса Variable-expression, но также и при помощи Selection
variable выражений с asterisk-символом «звёздочка»

<div th:object="${session.person}">
 <p>Name: <span th:text="*{firstName}">Elliotte</span>.</p>
 <p>Surname: <span th:text="*{lastName}">Rusty</span>.</p>
 <p>Nationality: <span th:text="*{phone}">5473498745</span>.</p>
 </div>
эквивалентно
<div>
 <p>Name: <span th:text="${session.person.firstName}">Elliotte/span>.</p>
 <p>Surname: <span th:text="${session.person.lastName}">Rusty</span>.</p>
 <p>Nationality: <span
th:text="${session.person.phone}">5473498745</span>.</p>
</div>

Link URL @{. . .} 2 типа ЮРЛ - обсолютные и относительные (к странице, контексту, серверу, протоколу )
Link URL @{ преобразуются в фактические ЮРЛ адреса, пр ипомощи объекта реализующего  интерфейса АЙЛИНК БИЛДЕР
для приложения на основе сервер API  по умолчанию рег. реализация стандарт билдер.
для указания нескольких значенийф используют запятые
<!--'http://localhost:8080/shop/order/details?orderId=123'
<a href="details.html"
th:href="@{http://localhost:8080/shop/order/details(orderId=${o.id})}">
view</a>
<!--'/shop/order/process?execId=3&execType=FAST'-->
<a href="details.html"
th:href="@{/order/process(execId=${execId},execType='FAST')}">view</a>
<!--'/shop/order/3/details'-->
<a href="details.html"
th:href="@{/order/{orderId}/details(orderId=${o.id})}">view</a>

Сравнение выражений
<p th:text="${bookItems.count > 0}">true</p>
<p th:text="${bookItems.count &gt; 0}">true</p>
<p th:text="${bookItems.count gt 0}">true</p>
ХМЛ запрещает использование <> для сравнения можно текстовые операторы
• gt (>)
• lt (<)
• ge (>=)
• le (<=)
• not (!)
• eq (==)
• neq/ne (!=)

Условные выражения
<tr th:class="${row.index % 2 == 0}?
'even' : 'odd'">
...
</tr>
<tr th:class="${row.index % 2 == 0}?
(${row.first}? 'first' : 'even') : 'odd'">
 ...
</tr>
<tr th:class="${row.index % 2 == 0}? 'alt'">
 ...
</tr>

Elvis оператор ?: (выполняет 2 выражения : исп. 1 выражение если его вычесление ны возвр. 0, в противном случае вып. 2-ая часть после ЭЛВИС оператора  )
<p>Age: <span th:text="*{${session.user.age}?:
'(no age specified)'">27</span>.</p>
//эквивалентно
<p>Age: <span th:text="${session.user.age != null}?
${session.user.age} : '(no age specified)'">27</span>.</p>
//вложенные условия
<div th:object="${session.user}">
<p> Name:<span th:text="*{firstName}?: (*{admin}? 'Admin' :
#{default.username})">Vasily</span>
</p>
</div>

th:each (передаем шаблону список объектов а в разметке при помощи th:each определять итерацию по всем объектам из этого списка, генерируя каждого кусок типового фрагмента(в нашем случае - строка таблицы))
Атрибут для описания выражения, по которому Thymeleaf, проходя
по переданному списку значений или иному итерируемому объекту,
повторяет фрагмент типового кода разметки, используя в качестве
контента значения из списка
<table>
 <tr>
 <th>TITLE</th>
 <th>AUTHOR</th>
 <th>PRICE</th>
 </tr>
 <tr th:each="book : ${bookShelf}">
 <td th:text="${book.title}">Java for pro</td>
 <td th:text="${book.author}">Milosh Javovsky</td>
 <td th:text="${book.price}>500pln</td>
 </tr>
</table>

****************

th:if (какой т офрагмент шаблона появляется в результате соблюдения условия)
<table>
 <tr>
 <th>TITLE</th><th>AUTHOR</th><th>PRICE</th>
 </tr>
 <tr th:each="book : ${bookShelf}">
 <td th:text="${book.title}">Java for pro</td>
 <td th:text="${book.author}">Milosh Javovsky</td>
 <td th:text="${book.price}>500pln</td>
<td>
<span th:text="${#lists.size(book.comments)}">2</span>
 <a href="comments.html"
th:href="@{/books/comments(bookId=${book.id})}"
 th:if="${not #lists.isEmpty(book.comments)}">view</a>
 </td>
 </tr>
</table>

th:switch ()
Thymeleaf switch-конструкция аналогична конструкции switch-case
в Java. В атрибуте th:switch указывается проверяемое значение,
далее, по очереди, проводится сравнение со значениями,
записанными в атрибутах th:case
<div th:switch="${user.role}">
 <p th:case="'admin'">User is an administrator</p>
 <p th:case="#{roles.manager}">User is a manager</p>
 <p th:case="*">User is some other thing</p>  дефолтное значение
</div>

