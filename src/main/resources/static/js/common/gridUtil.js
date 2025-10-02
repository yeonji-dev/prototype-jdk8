const grid = tui.Grid;
grid.applyTheme("default", {
  outline: {
    border: "transparent",
  },
  area: {
    header: {
      background: "#fff",
      border: "none",
    },
    body: {
      background: "#fff",
    },
  },
  cell: {
    header: {
      background: "#f4f5f7",
      border: "none",
      showVerticalBorder: false,
      showHorizontalBorder: false,
    },
    rowHeader: {
      // background: '#f4f5f7',
    },
  },
});

const gridUtil = (function () {
  const createGridWithPost = function ({
    el,
    url,
    params,
    columns,
    paginationEl,
    complexColumns,
    headerHeight,
    rowHeaderType,
    onGridUpdated,
  }) {
    return new tui.Grid({
      el: document.getElementById(el),
      data: {
        initialRequest: true,
        api: {
          readData: {
            url,
            method: "POST",
            contentType: "application/json",
            initParams: params,
            serializer: (params) => JSON.stringify(params),
          },
        },
      },
      pageOptions: {
        useClient: false,
        perPage: params.size,
      },
      pagination: paginationEl
        ? { el: paginationEl, type: "numbers" }
        : undefined,
      scrollX: false,
      scrollY: false,
      header:
        complexColumns || headerHeight
          ? {
              height: headerHeight || 40,
              complexColumns: complexColumns || [],
            }
          : undefined,
      rowHeight: 56,
      bodyHeight: "auto",
      scrollX: false,
      scrollY: false,
      columns,
      rowHeaders: rowHeaderType ? [rowHeaderType] : undefined,
      onGridUpdated: onGridUpdated || undefined,
    });
  };

  const createGridWithGet = function ({
    el,
    url,
    params,
    columns,
    paginationEl,
    complexColumns,
    headerHeight,
    rowHeaderType,
    onGridUpdated,
  }) {
    const grid = new tui.Grid({
      el: document.getElementById(el),
      data: {
        initialRequest: true,
        api: {
          readData: {
            url: () => url,
            method: "GET",
            initParams: params,
          },
        },
      },
      pageOptions: {
        useClient: false,
        perPage: params.size || 10,
      },
      pagination: paginationEl ? { el: paginationEl, type: "numbers" } : undefined,
      scrollX: false,
      scrollY: false,
      header:
        complexColumns || headerHeight
          ? {
              height: headerHeight || 56,
              complexColumns: complexColumns || [],
            }
          : undefined,
      rowHeight: 56,
      bodyHeight: "auto",
      scrollX: false,
      scrollY: false,
      columns,
      rowHeaders: rowHeaderType ? [rowHeaderType] : undefined,
      onGridUpdated: onGridUpdated || undefined,
    });

    grid.on("onGridMounted", () => {
      // if (typeof getParams === 'function') {
      //     const params = getParams(size, 1);
      //     grid.readData(1, params, true);
      // }
    });

    return grid;
  };

  const createGridWithClientData = function ({
    el,
    data,
    columns,
    size = 10,
    paginationSelector,
    headerHeight,
  }) {
    return new tui.Grid({
      el: document.getElementById(el),
      data: data,
      pageOptions: {
        useClient: true,
        perPage: size,
      },
      pagination: paginationSelector
        ? { el: document.getElementById(paginationSelector), type: "scroll" }
        : false,
      header: {
        height: headerHeight || 40,
      },
      scrollX: false,
      scrollY: false,
      columns,
    });
  };

  const createGridWithData = function ({
    el,
    data,
    columns,
    size = 10,
    paginationSelector,
    headerHeight,
  }) {
    return new tui.Grid({
      el: document.getElementById(el),
      data: data,
      pageOptions: {
        useClient: true,
        perPage: size,
      },
      pagination: paginationSelector
        ? { el: document.getElementById(paginationSelector), type: "scroll" }
        : false,
      header: {
        height: headerHeight || 40,
      },
      scrollX: false,
      scrollY: false,
      columns,
    });
  };

  return {
    createGridWithPost,
    createGridWithGet,
    createGridWithClientData,
    createGridWithData,
  };
})();
