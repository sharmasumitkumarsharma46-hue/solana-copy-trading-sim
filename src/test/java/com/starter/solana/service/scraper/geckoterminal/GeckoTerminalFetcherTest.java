package com.starter.solana.service.scraper.geckoterminal;

import org.junit.jupiter.api.Test;

import java.util.List;

class GeckoTerminalFetcherTest {




    @Test
    void fetchTokenData() {
        String html2 = "<div class=\"w-full\">\n" +
                "  <div class=\"mx-4\" style=\"left: 57px; top: 0px;\">\n" +
                "    <div class=\"rounded border border-gray-800 flex h-[calc(3.25rem+2px)] w-full items-center space-x-2 rounded-b-none bg-gray-950 p-3 sm:max-w-full\">\n" +
                "      <div class=\"size-6 shrink-0\">\n" +
                "        <div class=\"flex items-center\">\n" +
                "          <button class=\"size-full rounded-[0.25rem] bg-card p-1 transition-ease-colors hover:bg-hover-2\" aria-label=\"Reset Filters\">\n" +
                "            <svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 24 24\" fill=\"currentColor\" aria-hidden=\"true\" data-slot=\"icon\" class=\"text-secondary\">\n" +
                "              <path fill-rule=\"evenodd\" d=\"M5.47 5.47a.75.75 0 0 1 1.06 0L12 10.94l5.47-5.47a.75.75 0 1 1 1.06 1.06L13.06 12l5.47 5.47a.75.75 0 1 1-1.06 1.06L12 13.06l-5.47 5.47a.75.75 0 0 1-1.06-1.06L10.94 12 5.47 6.53a.75.75 0 0 1 0-1.06Z\" clip-rule=\"evenodd\"></path>\n" +
                "            </svg>\n" +
                "          </button>\n" +
                "        </div>\n" +
                "      </div>\n" +
                "      <div class=\"keen-slider z-0 -mr-5 flex w-full items-center overflow-x-hidden gradient-mask-r-[white_calc(100%-4rem)]\">\n" +
                "        <div class=\"keen-slider__slide min-w-fit max-w-fit pointer-events-auto inline-flex items-center rounded-lg border border-gray-800 h-8 gap-2 py-1 pl-3 pr-1 *:h-6 cursor-not-allowed opacity-50 *:cursor-not-allowed\" style=\"transform: translate3d(0px, 0px, 0px);\">\n" +
                "          <button disabled=\"\" class=\"body-2 group/pill flex items-center gap-2 whitespace-nowrap capitalize\">Chains <span class=\"caption-2 inline-flex h-full items-center rounded-md normal-case\">\n" +
                "              <div class=\"flex items-center gap-1\">\n" +
                "                <div class=\"flex -space-x-1\">\n" +
                "                  <img alt=\"Solana\" loading=\"lazy\" width=\"25\" height=\"25\" decoding=\"async\" data-nimg=\"1\" class=\"flex flex-shrink-0 h-4 w-4 shrink-0 rounded-full border-2 border-black bg-black\" srcset=\"/_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2Fttmzp815hr8hanm6bwxp549dq9rp&amp;w=32&amp;q=75 1x, /_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2Fttmzp815hr8hanm6bwxp549dq9rp&amp;w=64&amp;q=75 2x\" src=\"/_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2Fttmzp815hr8hanm6bwxp549dq9rp&amp;w=64&amp;q=75\" style=\"color: transparent;\">\n" +
                "                </div>\n" +
                "              </div>\n" +
                "            </span>\n" +
                "          </button>\n" +
                "        </div>\n" +
                "        <div class=\"keen-slider__slide min-w-fit max-w-fit pointer-events-auto inline-flex items-center rounded-lg border border-gray-800 h-8 gap-2 py-1 pl-3 pr-1 *:h-6 transition-ease-colors hover:bg-gray-900\" style=\"transform: translate3d(8px, 0px, 0px);\">\n" +
                "          <button class=\"body-2 group/pill flex items-center gap-2 whitespace-nowrap capitalize\">sort <span class=\"caption-2 inline-flex h-full items-center rounded-md bg-gray-900 px-1.5 transition-ease-colors group-hover/pill:bg-hover-2 uppercase\">Age</span>\n" +
                "          </button>\n" +
                "        </div>\n" +
                "        <div class=\"keen-slider__slide min-w-fit max-w-fit pointer-events-auto inline-flex items-center rounded-lg border border-gray-800 h-8 gap-2 py-1 pl-3 pr-1 *:h-6 transition-ease-colors hover:bg-gray-900\" style=\"transform: translate3d(16px, 0px, 0px);\">\n" +
                "          <button class=\"body-2 group/pill flex items-center gap-2 whitespace-nowrap capitalize\">Age <span class=\"caption-2 inline-flex h-full items-center rounded-md bg-gray-900 px-1.5 transition-ease-colors group-hover/pill:bg-hover-2 normal-case\">1H to 24H</span>\n" +
                "          </button>\n" +
                "          <button aria-label=\"Remove filter pool_creation_hours_ago\" class=\"aspect-square w-auto shrink-0 rounded-md p-1 transition-ease-colors hover:bg-hover-2\">\n" +
                "            <svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 20 20\" fill=\"currentColor\" aria-hidden=\"true\" data-slot=\"icon\">\n" +
                "              <path d=\"M6.28 5.22a.75.75 0 0 0-1.06 1.06L8.94 10l-3.72 3.72a.75.75 0 1 0 1.06 1.06L10 11.06l3.72 3.72a.75.75 0 1 0 1.06-1.06L11.06 10l3.72-3.72a.75.75 0 0 0-1.06-1.06L10 8.94 6.28 5.22Z\"></path>\n" +
                "            </svg>\n" +
                "          </button>\n" +
                "        </div>\n" +
                "        <div class=\"keen-slider__slide min-w-fit max-w-fit pointer-events-auto inline-flex items-center rounded-lg border border-gray-800 h-8 gap-2 py-1 pl-3 pr-1 *:h-6 transition-ease-colors hover:bg-gray-900\" style=\"transform: translate3d(24px, 0px, 0px);\">\n" +
                "          <button class=\"body-2 group/pill flex items-center gap-2 whitespace-nowrap capitalize\">Liq <span class=\"caption-2 inline-flex h-full items-center rounded-md bg-gray-900 px-1.5 transition-ease-colors group-hover/pill:bg-hover-2 normal-case\">20,000</span>\n" +
                "          </button>\n" +
                "          <button aria-label=\"Remove filter liquidity\" class=\"aspect-square w-auto shrink-0 rounded-md p-1 transition-ease-colors hover:bg-hover-2\">\n" +
                "            <svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 20 20\" fill=\"currentColor\" aria-hidden=\"true\" data-slot=\"icon\">\n" +
                "              <path d=\"M6.28 5.22a.75.75 0 0 0-1.06 1.06L8.94 10l-3.72 3.72a.75.75 0 1 0 1.06 1.06L10 11.06l3.72 3.72a.75.75 0 1 0 1.06-1.06L11.06 10l3.72-3.72a.75.75 0 0 0-1.06-1.06L10 8.94 6.28 5.22Z\"></path>\n" +
                "            </svg>\n" +
                "          </button>\n" +
                "        </div>\n" +
                "        <div class=\"keen-slider__slide min-w-fit max-w-fit pointer-events-auto inline-flex items-center rounded-lg border border-gray-800 h-8 gap-2 py-1 pl-3 pr-1 *:h-6 transition-ease-colors hover:bg-gray-900\" style=\"transform: translate3d(32px, 0px, 0px);\">\n" +
                "          <button class=\"body-2 group/pill flex items-center gap-2 whitespace-nowrap capitalize\">TXN <span class=\"caption-2 inline-flex h-full items-center rounded-md bg-gray-900 px-1.5 transition-ease-colors group-hover/pill:bg-hover-2 normal-case\">1,000</span>\n" +
                "          </button>\n" +
                "          <button aria-label=\"Remove filter tx_count\" class=\"aspect-square w-auto shrink-0 rounded-md p-1 transition-ease-colors hover:bg-hover-2\">\n" +
                "            <svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 20 20\" fill=\"currentColor\" aria-hidden=\"true\" data-slot=\"icon\">\n" +
                "              <path d=\"M6.28 5.22a.75.75 0 0 0-1.06 1.06L8.94 10l-3.72 3.72a.75.75 0 1 0 1.06 1.06L10 11.06l3.72 3.72a.75.75 0 1 0 1.06-1.06L11.06 10l3.72-3.72a.75.75 0 0 0-1.06-1.06L10 8.94 6.28 5.22Z\"></path>\n" +
                "            </svg>\n" +
                "          </button>\n" +
                "        </div>\n" +
                "        <span class=\"keen-slider__slide pointer-events-none invisible block h-5 w-5 min-w-5 max-w-5\" aria-hidden=\"true\" style=\"transform: translate3d(40px, 0px, 0px);\"></span>\n" +
                "      </div>\n" +
                "      <button class=\"justify-center gap-1 font-normal text-white focus:outline-none transition-all duration-150 active:translate-y-2 bg-gray-900 border border-gray-800 shadow-button-tertiary hover:bg-gray-800 hover:shadow-gray-600 hover:border-gray-600 px-5 py-1.5 text-sm active:transform-none shadow-none z-[1] ml-auto flex !h-7 items-center rounded-full !px-2\" aria-label=\"Edit Filter\">\n" +
                "        <svg xmlns=\"http://www.w3.org/2000/svg\" fill=\"none\" viewBox=\"0 0 24 24\" stroke-width=\"1.5\" stroke=\"currentColor\" aria-hidden=\"true\" data-slot=\"icon\" class=\"h-3 w-3\">\n" +
                "          <path stroke-linecap=\"round\" stroke-linejoin=\"round\" d=\"m16.862 4.487 1.687-1.688a1.875 1.875 0 1 1 2.652 2.652L10.582 16.07a4.5 4.5 0 0 1-1.897 1.13L6 18l.8-2.685a4.5 4.5 0 0 1 1.13-1.897l8.932-8.931Zm0 0L19.5 7.125M18 14v4.75A2.25 2.25 0 0 1 15.75 21H5.25A2.25 2.25 0 0 1 3 18.75V8.25A2.25 2.25 0 0 1 5.25 6H10\"></path>\n" +
                "        </svg>\n" +
                "        <span class=\"caption-2 my-auto hidden whitespace-nowrap uppercase sm:inline-block\">Filter</span>\n" +
                "      </button>\n" +
                "      <form></form>\n" +
                "    </div>\n" +
                "  </div>\n" +
                "  <div class=\"scrollbar-thin overflow-y-auto focus:outline-none mx-4\">\n" +
                "    <div class=\"relative\" style=\"height: 2731px;\">\n" +
                "      <div class=\"\">\n" +
                "        <table class=\"absolute left-0 top-0 w-full border-separate border-spacing-0\" style=\"transform: translateY(0px);\">\n" +
                "          <thead>\n" +
                "            <tr class=\"group overflow-y-auto text-sm h-row-xl xl:h-row-lg text-gray-200\" data-index=\"0\">\n" +
                "              <th scope=\"col\" class=\"caption-2 whitespace-nowrap text-left text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 sticky left-0 z-10 text-secondary border-t-0 !rounded-none\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">\n" +
                "                  <div class=\"flex items-center gap-1\">Pool <div class=\"h-4 w-4 shrink-0 cursor-help\">\n" +
                "                      <svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 20 20\" fill=\"currentColor\" aria-hidden=\"true\" data-slot=\"icon\" class=\"h-4 w-4 text-gray-400\">\n" +
                "                        <path fill-rule=\"evenodd\" d=\"M18 10a8 8 0 1 1-16 0 8 8 0 0 1 16 0ZM8.94 6.94a.75.75 0 1 1-1.061-1.061 3 3 0 1 1 2.871 5.026v.345a.75.75 0 0 1-1.5 0v-.5c0-.72.57-1.172 1.081-1.287A1.5 1.5 0 1 0 8.94 6.94ZM10 15a1 1 0 1 0 0-2 1 1 0 0 0 0 2Z\" clip-rule=\"evenodd\"></path>\n" +
                "                      </svg>\n" +
                "                    </div>\n" +
                "                  </div>\n" +
                "                </div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">\n" +
                "                  <span>Price</span>\n" +
                "                </div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"inline-flex text-gray-200 cursor-pointer select-none transition-ease-colors hover:text-gray-200\">Age <svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 20 20\" fill=\"currentColor\" aria-hidden=\"true\" data-slot=\"icon\" class=\"ml-1 inline h-4 w-4\">\n" +
                "                    <path fill-rule=\"evenodd\" d=\"M2 3.75A.75.75 0 0 1 2.75 3h11.5a.75.75 0 0 1 0 1.5H2.75A.75.75 0 0 1 2 3.75ZM2 7.5a.75.75 0 0 1 .75-.75h6.365a.75.75 0 0 1 0 1.5H2.75A.75.75 0 0 1 2 7.5ZM14 7a.75.75 0 0 1 .55.24l3.25 3.5a.75.75 0 1 1-1.1 1.02l-1.95-2.1v6.59a.75.75 0 0 1-1.5 0V9.66l-1.95 2.1a.75.75 0 1 1-1.1-1.02l3.25-3.5A.75.75 0 0 1 14 7ZM2 11.25a.75.75 0 0 1 .75-.75H7A.75.75 0 0 1 7 12H2.75a.75.75 0 0 1-.75-.75Z\" clip-rule=\"evenodd\"></path>\n" +
                "                  </svg>\n" +
                "                </div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">TXN</div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">5m</div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">1h</div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">6h</div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">24h</div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">Vol</div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">Liq</div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">\n" +
                "                  <div class=\"flex justify-end gap-1\">MCAP/HLDR <div class=\"h-4 w-4 shrink-0 cursor-help\">\n" +
                "                      <svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 20 20\" fill=\"currentColor\" aria-hidden=\"true\" data-slot=\"icon\" class=\"h-4 w-4 text-gray-400\">\n" +
                "                        <path fill-rule=\"evenodd\" d=\"M18 10a8 8 0 1 1-16 0 8 8 0 0 1 16 0ZM8.94 6.94a.75.75 0 1 1-1.061-1.061 3 3 0 1 1 2.871 5.026v.345a.75.75 0 0 1-1.5 0v-.5c0-.72.57-1.172 1.081-1.287A1.5 1.5 0 1 0 8.94 6.94ZM10 15a1 1 0 1 0 0-2 1 1 0 0 0 0 2Z\" clip-rule=\"evenodd\"></path>\n" +
                "                      </svg>\n" +
                "                    </div>\n" +
                "                  </div>\n" +
                "                </div>\n" +
                "              </th>\n" +
                "              <th scope=\"col\" class=\"caption-2 z-10 whitespace-nowrap text-xs font-normal uppercase tracking-wider border-b border-gray-800/80 bg-gray-950 transition-all ease-in-out hover:bg-gray-900 px-4 py-2 first:rounded-tl first:border-l last:rounded-tr last:border-r md:py-3 text-secondary border-t-0 !rounded-none text-right\">\n" +
                "                <div class=\"cursor-pointer select-none transition-ease-colors hover:text-gray-200\">FDV</div>\n" +
                "              </th>\n" +
                "            </tr>\n" +
                "          </thead>\n" +
                "          <tbody>\n" +
                "            <tr class=\"group overflow-y-auto text-sm h-row-xl xl:h-row-lg text-gray-300\" data-index=\"1\">\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r sticky left-0 z-10\" colspan=\"1\">\n" +
                "                <a class=\"flex w-44 items-center gap-1.5 overflow-hidden md:w-72 md:gap-2 xl:w-[21rem]\" href=\"/solana/pools/jsZtAaN7te4dPQtEJAzHYtxqjWRkKrUwQ3f6kAk3BMA\">\n" +
                "                  <div class=\"flex\">\n" +
                "                    <span class=\"flex w-fit items-center justify-center gap-1 rounded-sm px-1.5 py-0.5 caption-4 bg-gray-900 text-gray-400 my-1.5 text-3xs leading-[0.625rem]\">1</span>\n" +
                "                  </div>\n" +
                "                  <div class=\"flex items-center justify-center bg-gray-800 font-medium uppercase size-7.5 shrink-0 rounded text-tertiary\">\n" +
                "                    <span class=\"my-auto h-fit text-center leading-[0]\">Z</span>\n" +
                "                  </div>\n" +
                "                  <div class=\"caption-1 truncate flex flex-col font-light text-gray-400 xl:flex-row xl:items-center\" title=\"ZB / SOL\">\n" +
                "                    <span>\n" +
                "                      <span class=\"text-gray-200\">ZB</span>/SOL </span>\n" +
                "                    <span class=\"caption-3 truncate text-gray-500 hover:no-underline xl:ml-2\">ZeroByte</span>\n" +
                "                  </div>\n" +
                "                </a>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-sm\">\n" +
                "                  <span>$0.0005802</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right\" colspan=\"1\">\n" +
                "                <span class=\"text-fresh-green\" title=\"Dec 11, 2024, 11:19 AM\">1h</span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
                "                <span>17,133</span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-buy\">\n" +
                "                  <span>37.73%</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-buy\">\n" +
                "                  <span>181.19%</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-buy\">\n" +
                "                  <span>389.9%</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-buy\">\n" +
                "                  <span>389.9%</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-gray-200\">\n" +
                "                  <span>$3.43M</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
                "                <span>$101.73K</span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right\" colspan=\"1\">\n" +
                "                <span>$194.55</span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
                "                <span>$581.16K</span>\n" +
                "              </td>\n" +
                "            </tr>\n" +
                "            <tr class=\"group overflow-y-auto text-sm h-row-xl xl:h-row-lg text-gray-300\" data-index=\"2\">\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r sticky left-0 z-10\" colspan=\"1\">\n" +
                "                <a class=\"flex w-44 items-center gap-1.5 overflow-hidden md:w-72 md:gap-2 xl:w-[21rem]\" href=\"/solana/pools/E8WnMBZV1FLNCcQ8JfZvoP36gRcYdayUaWxnAZhKqrdK\">\n" +
                "                  <div class=\"flex\">\n" +
                "                    <span class=\"flex w-fit items-center justify-center gap-1 rounded-sm px-1.5 py-0.5 caption-4 bg-gray-900 text-gray-400 my-1.5 text-3xs leading-[0.625rem]\">2</span>\n" +
                "                  </div>\n" +
                "                  <img alt=\"Mshango\" title=\"Mshango\" loading=\"lazy\" width=\"30\" height=\"30\" decoding=\"async\" data-nimg=\"1\" class=\"flex flex-shrink-0 size-7.5 shrink-0 rounded text-tertiary\" srcset=\"/_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2Fsa0nzuo4dtgvc8ufmu2j5wts66qs&amp;w=32&amp;q=75 1x, /_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2Fsa0nzuo4dtgvc8ufmu2j5wts66qs&amp;w=64&amp;q=75 2x\" src=\"/_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2Fsa0nzuo4dtgvc8ufmu2j5wts66qs&amp;w=64&amp;q=75\" style=\"color: transparent;\">\n" +
                "                  <div class=\"caption-1 truncate flex flex-col font-light text-gray-400 xl:flex-row xl:items-center\" title=\"Mshango / SOL\">\n" +
                "                    <span>\n" +
                "                      <span class=\"text-gray-200\">Mshango</span>/SOL </span>\n" +
                "                    <span class=\"caption-3 truncate text-gray-500 hover:no-underline xl:ml-2\">New Disney Lion</span>\n" +
                "                  </div>\n" +
                "                </a>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-sm\">\n" +
                "                  <span>$0.0000732</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right\" colspan=\"1\">\n" +
                "                <span class=\"text-fresh-green\" title=\"Dec 11, 2024, 11:19 AM\">1h</span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
                "                <span>5,664</span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-sell\">\n" +
                "                  <span>-0.78%</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-buy\">\n" +
                "                  <span>9.87%</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-buy\">\n" +
                "                  <span>31.33%</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-buy\">\n" +
                "                  <span>31.33%</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
                "                <span class=\"text-gray-200\">\n" +
                "                  <span>$1.19M</span>\n" +
                "                </span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
                "                <span>$131.88K</span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right\" colspan=\"1\">\n" +
                "                <span>$187.49</span>\n" +
                "              </td>\n" +
                "              <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
                "                <span>$148.28K</span>\n" +
                "              </td>\n" +
                "            </tr>\n" +
                "\n" +
                "          </tbody>\n" +
                "        </table>\n" +
                "      </div>\n" +
                "    </div>\n" +
                "  </div>\n" +
                "  <div class=\"no-scrollbar flex items-center py-1 sm:flex-none my-2 md:my-4\">\n" +
                "    <div class=\"flex flex-1 items-center justify-center\">\n" +
                "      <div>\n" +
                "        <nav class=\"relative z-0 inline-flex -space-x-px rounded-md shadow-sm\" aria-label=\"Pagination\">\n" +
                "          <a aria-label=\"Prev\" class=\"relative inline-flex items-center border px-4 py-2 text-sm font-medium hover:bg-gray-50 dark:hover:bg-gray-700 dark:hover:text-gray-300 rounded-l-md px-2 border-gray-200 text-gray-400 dark:border-gray-800 dark:bg-black pointer-events-none\" href=\"/solana/pools?sort=-pool_creation_date&amp;pool_creation_hours_ago%5Blte%5D=24&amp;liquidity%5Bgte%5D=20000&amp;pool_creation_hours_ago%5Bgte%5D=1&amp;tx_count_24h%5Bgte%5D=1000\">\n" +
                "            <svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 20 20\" fill=\"currentColor\" aria-hidden=\"true\" data-slot=\"icon\" class=\"h-4 w-4\">\n" +
                "              <path fill-rule=\"evenodd\" d=\"M11.78 5.22a.75.75 0 0 1 0 1.06L8.06 10l3.72 3.72a.75.75 0 1 1-1.06 1.06l-4.25-4.25a.75.75 0 0 1 0-1.06l4.25-4.25a.75.75 0 0 1 1.06 0Z\" clip-rule=\"evenodd\"></path>\n" +
                "            </svg>\n" +
                "            <span class=\"hidden pr-2 sm:block\">Prev</span>\n" +
                "          </a>\n" +
                "          <a class=\"relative inline-flex items-center border px-4 py-2 text-sm font-medium hover:bg-gray-50 dark:hover:bg-gray-700 dark:hover:text-gray-300 z-10 border-violet-400 bg-violet-50 text-violet-600 dark:border-gray-300 dark:bg-gray-600 dark:text-gray-200 pointer-events-none\" href=\"/solana/pools?sort=-pool_creation_date&amp;pool_creation_hours_ago%5Blte%5D=24&amp;liquidity%5Bgte%5D=20000&amp;pool_creation_hours_ago%5Bgte%5D=1&amp;tx_count_24h%5Bgte%5D=1000\">1</a>\n" +
                "          <a class=\"relative inline-flex items-center border px-4 py-2 text-sm font-medium hover:bg-gray-50 dark:hover:bg-gray-700 dark:hover:text-gray-300 border-gray-200 text-gray-400 dark:border-gray-800 dark:bg-black\" href=\"/solana/pools?sort=-pool_creation_date&amp;pool_creation_hours_ago%5Blte%5D=24&amp;liquidity%5Bgte%5D=20000&amp;pool_creation_hours_ago%5Bgte%5D=1&amp;tx_count_24h%5Bgte%5D=1000&amp;page=2\">2</a>\n" +
                "          <a class=\"relative inline-flex items-center border px-4 py-2 text-sm font-medium hover:bg-gray-50 dark:hover:bg-gray-700 dark:hover:text-gray-300 border-gray-200 text-gray-400 dark:border-gray-800 dark:bg-black\" href=\"/solana/pools?sort=-pool_creation_date&amp;pool_creation_hours_ago%5Blte%5D=24&amp;liquidity%5Bgte%5D=20000&amp;pool_creation_hours_ago%5Bgte%5D=1&amp;tx_count_24h%5Bgte%5D=1000&amp;page=3\">3</a>\n" +
                "          <a aria-label=\"Next\" class=\"relative inline-flex items-center border px-4 py-2 text-sm font-medium hover:bg-gray-50 dark:hover:bg-gray-700 dark:hover:text-gray-300 rounded-r-md px-2 border-gray-200 text-gray-400 dark:border-gray-800 dark:bg-black\" href=\"/solana/pools?sort=-pool_creation_date&amp;pool_creation_hours_ago%5Blte%5D=24&amp;liquidity%5Bgte%5D=20000&amp;pool_creation_hours_ago%5Bgte%5D=1&amp;tx_count_24h%5Bgte%5D=1000&amp;page=2\">\n" +
                "            <span class=\"hidden pl-2 sm:block\">Next</span>\n" +
                "            <svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 20 20\" fill=\"currentColor\" aria-hidden=\"true\" data-slot=\"icon\" class=\"h-4 w-4\">\n" +
                "              <path fill-rule=\"evenodd\" d=\"M8.22 5.22a.75.75 0 0 1 1.06 0l4.25 4.25a.75.75 0 0 1 0 1.06l-4.25 4.25a.75.75 0 0 1-1.06-1.06L11.94 10 8.22 6.28a.75.75 0 0 1 0-1.06Z\" clip-rule=\"evenodd\"></path>\n" +
                "            </svg>\n" +
                "          </a>\n" +
                "        </nav>\n" +
                "      </div>\n" +
                "    </div>\n" +
                "  </div>\n" +
                "</div>";

        List<GeckoTerminalData> tokenData = GeckoTerminalFetcher.fetchTokenData(html2);

        System.out.println(tokenData);
        System.out.println("wait");
    }



    static String html = "<tbody>\n" +
            "  <tr class=\"group overflow-y-auto text-sm h-row-xl xl:h-row-lg text-gray-300\" data-index=\"1\">\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r sticky left-0 z-10\" colspan=\"1\">\n" +
            "      <a class=\"flex w-44 items-center gap-1.5 overflow-hidden md:w-72 md:gap-2 xl:w-[21rem]\" href=\"/solana/pools/DatFTuxvf2osAJmD93FDceu6LK2JTaCzCufrs3Z4fgLv\">\n" +
            "        <div class=\"flex\">\n" +
            "          <span class=\"flex w-fit items-center justify-center gap-1 rounded-sm px-1.5 py-0.5 caption-4 bg-gray-900 text-gray-400 my-1.5 text-3xs leading-[0.625rem]\">1</span>\n" +
            "        </div>\n" +
            "        <img alt=\"Muigi\" title=\"Muigi\" loading=\"lazy\" width=\"30\" height=\"30\" decoding=\"async\" data-nimg=\"1\" class=\"flex flex-shrink-0 size-7.5 shrink-0 rounded text-tertiary\" srcset=\"/_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2F2aswx9dgi5jm4ibh5bh223kq903o&amp;w=32&amp;q=75 1x, /_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2F2aswx9dgi5jm4ibh5bh223kq903o&amp;w=64&amp;q=75 2x\" src=\"/_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2F2aswx9dgi5jm4ibh5bh223kq903o&amp;w=64&amp;q=75\" style=\"color: transparent;\">\n" +
            "        <div class=\"caption-1 truncate flex flex-col font-light text-gray-400 xl:flex-row xl:items-center\" title=\"Muigi / SOL\">\n" +
            "          <span>\n" +
            "            <span class=\"text-gray-200\">Muigi</span>/SOL </span>\n" +
            "          <span class=\"caption-3 truncate text-gray-500 hover:no-underline xl:ml-2\">Luigi Mangione: Marios Bro</span>\n" +
            "        </div>\n" +
            "      </a>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-sm\">\n" +
            "        <span>$0.00591</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right\" colspan=\"1\">\n" +
            "      <span class=\"text-fresh-green\" title=\"Dec 11, 2024, 10:50 AM\">1h</span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
            "      <span>1,053</span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-buy\">\n" +
            "        <span>4.25%</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-buy\">\n" +
            "        <span>17.05%</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-buy\">\n" +
            "        <span>134.04K%</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-buy\">\n" +
            "        <span>134.04K%</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-gray-200\">\n" +
            "        <span>$194.93K</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
            "      <span>$231.51K</span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right\" colspan=\"1\">\n" +
            "      <span>$1.86M</span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
            "      <span>$593.81M</span>\n" +
            "    </td>\n" +
            "  </tr>\n" +
            "  <tr class=\"group overflow-y-auto text-sm h-row-xl xl:h-row-lg text-gray-300\" data-index=\"2\">\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r sticky left-0 z-10\" colspan=\"1\">\n" +
            "      <a class=\"flex w-44 items-center gap-1.5 overflow-hidden md:w-72 md:gap-2 xl:w-[21rem]\" href=\"/solana/pools/ANFUSmmuiu356EAKJ1SQ49vmpEMu5aaB2g5uf9yVRJei\">\n" +
            "        <div class=\"flex\">\n" +
            "          <span class=\"flex w-fit items-center justify-center gap-1 rounded-sm px-1.5 py-0.5 caption-4 bg-gray-900 text-gray-400 my-1.5 text-3xs leading-[0.625rem]\">2</span>\n" +
            "        </div>\n" +
            "        <img alt=\"PENGU\" title=\"PENGU\" loading=\"lazy\" width=\"30\" height=\"30\" decoding=\"async\" data-nimg=\"1\" class=\"flex flex-shrink-0 size-7.5 shrink-0 rounded text-tertiary\" srcset=\"/_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2Fmlbikg6r7uc277trfygydxpina3w&amp;w=32&amp;q=75 1x, /_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2Fmlbikg6r7uc277trfygydxpina3w&amp;w=64&amp;q=75 2x\" src=\"/_next/image?url=https%3A%2F%2Fassets.geckoterminal.com%2Fmlbikg6r7uc277trfygydxpina3w&amp;w=64&amp;q=75\" style=\"color: transparent;\">\n" +
            "        <div class=\"caption-1 truncate flex flex-col font-light text-gray-400 xl:flex-row xl:items-center\" title=\"PENGU / USDC\">\n" +
            "          <span>\n" +
            "            <span class=\"text-gray-200\">PENGU</span>/USDC </span>\n" +
            "          <span class=\"caption-3 truncate text-gray-500 hover:no-underline xl:ml-2\">Pudgy Pengu1ns</span>\n" +
            "        </div>\n" +
            "      </a>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-sm\">\n" +
            "        <span>$0.01891</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right\" colspan=\"1\">\n" +
            "      <span class=\"text-fresh-green\" title=\"Dec 11, 2024, 10:50 AM\">1h</span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
            "      <span>1,221</span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-buy\">\n" +
            "        <span>0.03%</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-buy\">\n" +
            "        <span>69.35%</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-buy\">\n" +
            "        <span>69.35%</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right min-w-24 tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-buy\">\n" +
            "        <span>69.35%</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
            "      <span class=\"text-gray-200\">\n" +
            "        <span>$34.9M</span>\n" +
            "      </span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
            "      <span>$261.01M</span>\n" +
            "    </td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right\" colspan=\"1\">N/A</td>\n" +
            "    <td class=\"bg-black px-4 py-1 font-normal transition-all ease-in-out group-hover:bg-gray-900 md:py-2 whitespace-nowrap border-b border-gray-800/80 first:border-l last:border-r text-right tabular-nums\" colspan=\"1\">\n" +
            "      <span>$170.14M</span>\n" +
            "    </td>\n" +
            "  </tr>\n" +
            "</tbody>";

}