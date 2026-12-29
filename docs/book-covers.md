# 도서 표지 연결

2026-12-29 확인. `WEB-INF/tags/bookCover.tag`는 `tbl_book.b_thumbnail`에 저장된 파일명을 사용한다. `src/main/webapp/resources/img/books/`에 같은 이름의 파일이 있으면 그 표지를 표시한다. 새로 업로드한 파일은 기존 `/libraryUploadImg/` 경로로 불러온다. 표지가 없으면 ‘표지 없음’을 표시한다.

도서명 링크는 민음사에서 해당 판본을 확인한 페이지다.

| 도서 | ISBN | 프로젝트 표지 |
|---|---|---|
| [동물농장](https://minumsa.minumsa.com/book/1675/) | 9788937460050 | [337c5828b81f40cfb076b89f1ee659cb.jpg](../src/main/webapp/resources/img/books/337c5828b81f40cfb076b89f1ee659cb.jpg) |
| [파리대왕](https://minumsa.minumsa.com/book/1689/) | 9788937460197 | [8f747e07238649838b540418ec22babf.jpg](../src/main/webapp/resources/img/books/8f747e07238649838b540418ec22babf.jpg) |
| [데미안](https://minumsa.minumsa.com/book/1713/) | 9788937460449 | [66d268a9fb714bd28a7a940c39601344.jpg](../src/main/webapp/resources/img/books/66d268a9fb714bd28a7a940c39601344.jpg) |
| [수레바퀴 아래서](https://minumsa.minumsa.com/book/1719/) | 9788937460500 | [d5c0f5bbcf3f41bb9324d85ba95194a9.jpg](../src/main/webapp/resources/img/books/d5c0f5bbcf3f41bb9324d85ba95194a9.jpg) |
| [위대한 개츠비](https://minumsa.minumsa.com/book/1744/) | 9788937460753 | [a25f45794bd1411daabb6e6f37d1f9af.jpg](../src/main/webapp/resources/img/books/a25f45794bd1411daabb6e6f37d1f9af.jpg) |
| [1984](https://minumsa.minumsa.com/book/1746/) | 9788937460777 | [f52179061ece4de69d3c882a6f65bad7.jpg](../src/main/webapp/resources/img/books/f52179061ece4de69d3c882a6f65bad7.jpg) |
| [인간 실격](https://minumsa.minumsa.com/book/1771/) | 9788937461033 | [cef115e3e793442589c1fe265feaec1d.jpg](../src/main/webapp/resources/img/books/cef115e3e793442589c1fe265feaec1d.jpg) |
| [참을 수 없는 존재의 가벼움](https://minumsa.minumsa.com/book/2338/) | 9788937462344 | [d10f77be2584416fba519c5daabac947.jpg](../src/main/webapp/resources/img/books/d10f77be2584416fba519c5daabac947.jpg) |
| [페스트](https://minumsa.minumsa.com/book/2489/) | 9788937462672 | [ad1036737e734775bf6ddc54ed9004c0.jpg](../src/main/webapp/resources/img/books/ad1036737e734775bf6ddc54ed9004c0.jpg) |
| [노인과 바다](https://minumsa.minumsa.com/book/2569/) | 9788937462788 | [2939abe1aaa143bcaee5d3c0f545a3b2.jpg](../src/main/webapp/resources/img/books/2939abe1aaa143bcaee5d3c0f545a3b2.jpg) |
